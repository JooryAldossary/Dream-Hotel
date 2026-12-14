package hotel_managment_system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class DBConnection {
    private static final String URL = "jdbc:derby://localhost:1527/hotel_db";
    private static final String USER = System.getenv("DREAM_HOTEL_DB_USER");
    private static final String PASSWORD = System.getenv("DREAM_HOTEL_DB_PASSWORD");

   public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
