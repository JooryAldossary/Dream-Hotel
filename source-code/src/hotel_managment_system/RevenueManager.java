/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotel_managment_system;
import java.sql.Connection;
import java.sql.PreparedStatement;

/**
 *
 * @author aldos
 */
public class RevenueManager {

    public static void addRevenue(String description, double amount) {
        try {
            Connection conn = DBConnection.getConnection();

            String sql = "INSERT INTO Revenue (CheckInDate, CheckOutDate, Description, Amount) "
                       + "VALUES (?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            java.sql.Date today = java.sql.Date.valueOf(java.time.LocalDate.now());

            ps.setDate(1, today);          
            ps.setDate(2, today);          
            ps.setString(3, description);  
            ps.setDouble(4, amount);       

            ps.executeUpdate();

            ps.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

