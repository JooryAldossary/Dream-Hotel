"""Restore project assets and Derby libraries from the original repository archives."""
from pathlib import Path
from zipfile import ZipFile
import re

ROOT = Path(__file__).resolve().parent
SRC = ROOT / "source-code" / "src"
LIB = ROOT / "source-code" / "lib"

def restore(archive, selector, target):
    target.mkdir(parents=True, exist_ok=True)
    count = 0
    with ZipFile(ROOT / archive) as z:
        for item in z.infolist():
            if item.is_dir():
                continue
            parts = item.filename.split("/")
            if selector(parts):
                name = parts[-1]
                if name in ("", ".", "..") or "\\" in name:
                    raise ValueError("Unsafe archive entry")
                data = z.read(item)
                dest = target / name
                if dest.exists() and dest.read_bytes() != data:
                    raise RuntimeError(f"Refusing to overwrite modified file: {dest}")
                dest.write_bytes(data)
                count += 1
    print(f"{target.relative_to(ROOT)}: {count} files")

restore("Hotel_Managment_System.zip", lambda p: p[-3:-1] == ["src", "Image"] and Path(p[-1]).suffix.lower() in {".png", ".jpeg", ".jpg"}, SRC / "Image")
restore("ImageIcon.zip", lambda p: p[-2:-1] == ["ImageIcon"] and Path(p[-1]).suffix.lower() == ".png", SRC / "ImageIcon")
restore("db-derby-10.17.1.0-bin.zip", lambda p: p[-2:-1] == ["lib"] and p[-1] in {"derby.jar", "derbyclient.jar", "derbynet.jar", "derbyshared.jar", "derbytools.jar"}, LIB)
refs = set()
for file in SRC.rglob("*"):
    if file.suffix in {".java", ".form"}:
        refs.update(re.findall(r'/Image/([^"<>\r\n]+)', file.read_text(encoding="utf-8", errors="replace")))
missing = sorted(name for name in refs if not (SRC / "Image" / name).is_file())
if missing:
    raise SystemExit("Missing image resources: " + ", ".join(missing))
print(f"Verified {len(refs)} referenced image paths.")
print("Next: resolve NetBeans Absolute Layout library, configure Derby and build.")
