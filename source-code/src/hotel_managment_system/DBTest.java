package hotel_managment_system;

import java.sql.*;

public class DBTest {
    public static void main(String[] args) {
        DBInitializer.createTables();

        
        AdminDAO.insertDefaultAdmin("Dalal", "Dalal123");

        
        GuestDAO.registerGuest("1234567890", "Ali Ahmed", "0500000000", "pass123");
        boolean login = GuestDAO.loginGuest("1234567890", "pass123");
        System.out.println("Guest login: " + login);

        
        BookingDAO.bookRoom(101, "1234567890", "Standard", 200.0,
                java.sql.Date.valueOf("2025-05-10"),
                java.sql.Date.valueOf("2025-05-12"));

       
        ServiceDAO.bookService(101, "Ali Ahmed", "Gym", 2, 50.0);

        
        FeedbackDAO.submitFeedback(101, "Standard", "Ali Ahmed", "Very Satisfied", "Everything was great!");
    }
}



class DBInitializer {
    public static void createTables() {
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate("CREATE TABLE Admins (Username VARCHAR(50) PRIMARY KEY, Password VARCHAR(50))");
            stmt.executeUpdate("CREATE TABLE Rooms (RoomNumber INT PRIMARY KEY, RoomType VARCHAR(50), State VARCHAR(20), Price DOUBLE)");
            stmt.executeUpdate("CREATE TABLE Guests (NationalID VARCHAR(20) PRIMARY KEY, FullName VARCHAR(100), PhoneNumber VARCHAR(20), Password VARCHAR(50))");
            stmt.executeUpdate("CREATE TABLE Bookings (RoomNumber INT, NationalID VARCHAR(20), RoomType VARCHAR(50), Price DOUBLE, CheckIn DATE, CheckOut DATE)");
            stmt.executeUpdate("CREATE TABLE GuestServices (RoomNumber INT, ServiceType VARCHAR(50), GuestName VARCHAR(100), Duration INT, Price DOUBLE)");
            stmt.executeUpdate("CREATE TABLE Feedback (RoomNumber INT, RoomType VARCHAR(50), GuestName VARCHAR(100), Feedback VARCHAR(200), Comment VARCHAR(200))");
            stmt.executeUpdate("CREATE TABLE Employees (NationalID VARCHAR(20) PRIMARY KEY, Username VARCHAR(50), PhoneNumber VARCHAR(20), Password VARCHAR(50))");

            System.out.println("All tables created successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

class AdminDAO {
    public static boolean login(String username, String password) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM Admins WHERE Username = ? AND Password = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            return ps.executeQuery().next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void insertDefaultAdmin(String username, String password) {
        try (Connection conn = DBConnection.getConnection()) {
            String checkSql = "SELECT * FROM Admins WHERE Username = ?";
            PreparedStatement checkStmt = conn.prepareStatement(checkSql);
            checkStmt.setString(1, username);
            ResultSet rs = checkStmt.executeQuery();

            if (!rs.next()) {
                String insertSql = "INSERT INTO Admins (Username, Password) VALUES (?, ?)";
                PreparedStatement insertStmt = conn.prepareStatement(insertSql);
                insertStmt.setString(1, username);
                insertStmt.setString(2, password);
                insertStmt.executeUpdate();
                System.out.println("Default admin added.");
            } else {
                System.out.println("Admin already exists.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

class GuestDAO {
    public static boolean registerGuest(String id, String name, String phone, String password) {
    try (Connection conn = DBConnection.getConnection()) {
        String sql = "INSERT INTO Guests (NationalID, FullName, PhoneNumber, Password) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, id);
        ps.setString(2, name);
        ps.setString(3, phone);
        ps.setString(4, password);
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        e.printStackTrace(); 
        return false;
    }
}


    public static boolean loginGuest(String id, String password) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM Guests WHERE NationalID = ? AND Password = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, id);
            ps.setString(2, password);
            return ps.executeQuery().next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean updateGuest(String id, String name, String phone, String password) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "UPDATE Guests SET FullName=?, PhoneNumber=?, Password=? WHERE NationalID=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, password);
            ps.setString(4, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}

class BookingDAO {
    public static boolean bookRoom(int roomNumber, String nationalID, String roomType, double price, java.sql.Date checkIn, java.sql.Date checkOut) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO Bookings (RoomNumber, NationalID, RoomType, Price, CheckIn, CheckOut) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, roomNumber);
            ps.setString(2, nationalID);
            ps.setString(3, roomType);
            ps.setDouble(4, price);
            ps.setDate(5, checkIn);
            ps.setDate(6, checkOut);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}

class ServiceDAO {
    public static boolean bookService(int roomNumber, String guestName, String serviceType, int duration, double price) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO GuestServices (RoomNumber, ServiceType, GuestName, Duration, Price) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, roomNumber);
            ps.setString(2, serviceType);
            ps.setString(3, guestName);
            ps.setInt(4, duration);
            ps.setDouble(5, price);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}

class FeedbackDAO {
    public static boolean submitFeedback(int roomNumber, String roomType, String guestName, String feedback, String comment) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO Feedback (RoomNumber, RoomType, GuestName, Feedback, Comment) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, roomNumber);
            ps.setString(2, roomType);
            ps.setString(3, guestName);
            ps.setString(4, feedback);
            ps.setString(5, comment);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}