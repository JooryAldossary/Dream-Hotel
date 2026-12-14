# Dream Hotel

A desktop hotel management system developed as a collaborative university project at Imam Abdulrahman Bin Faisal University.

## Project Files

- [Browse Java source code](source-code/)
- [Original hotel management system archive (ZIP)](Hotel_Managment_System.zip)
- [Project description](Description.pdf)
- [SQL documentation](SQL.pdf)
- [Image and icon resources](ImageIcon.zip)
- [Apache Derby database package](db-derby-10.17.1.0-bin.zip)

## Contributors

Developed collaboratively as a university project at Imam Abdulrahman Bin Faisal University.

- Joory Aldossary
- Abrar Alkhalifah
- Ameera Alrashdi
- Fatima Alzayer
- Sukainah Alhassan
- Wasan Alzahrani
- Ruaa Alghamdi
- Kholod Alattas
- Ghada Alsubaie
- Batool Aldauwagh

## Features

- Guest registration, login, room availability and reservations.
- Hotel services, including food, gym and spa.
- Guest billing and feedback.
- Administration screens for rooms, employees, services and revenue.

## Technology stack

Java 22, Swing, JDBC, Apache Derby, Apache NetBeans and Ant.

## Local setup

1. Clone or download this repository.
2. Open `source-code/` as an existing NetBeans project with JDK 22.
3. Extract the original hotel project archive. Copy its nested project's `src/Image/` directory into `source-code/src/Image/`. Preserve the exact filenames and capitalization.
4. Create `source-code/lib/`. Extract the Derby package and copy `derby.jar`, `derbyclient.jar`, `derbynet.jar` and `derbyshared.jar` from its lib directory. Resolve the Derby, MySQL Connector/J 9.3.0, rs2xml and NetBeans Absolute Layout library references in Project Properties > Libraries as needed.
5. Start a local Derby network server on port 1527. Create or restore a local database named `hotel_db` using the schema in the SQL documentation. Use your own test data.
6. Set `DREAM_HOTEL_DB_USER` and `DREAM_HOTEL_DB_PASSWORD` in the environment before starting NetBeans. Do not commit real credentials.
7. Clean and Build, then Run. The configured entry point is `hotel_managment_system.Welcome_Page`.

## Repository status

The browsable copy includes Java sources, Swing forms and NetBeans configuration. Original images and dependency packages are retained in the archives; local extraction and dependency configuration are required. The browsable version has not been build-tested or end-to-end tested. Original archives have not completed a privacy review.
