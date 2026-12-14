/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package hotel_managment_system;

/**
 *
 * @author aldos
 */
import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;

public class Service_management extends javax.swing.JFrame {
    ImageIcon invalidDate = new ImageIcon("/Users/aldos/Downloads/invalidDate.png");
    ImageIcon invalidInputA = new ImageIcon("/Users/aldos/Downloads/invalidInputA.png");
    ImageIcon invalidInputG = new ImageIcon("/Users/aldos/Downloads/invalidInputG.png");
    ImageIcon validInput = new ImageIcon("/Users/aldos/Downloads/validInput.png");
    ImageIcon blankInput = new ImageIcon("/Users/aldos/Downloads/blankInput.png");
    ImageIcon notFound = new ImageIcon("/Users/aldos/Downloads/notFound.png");
    ImageIcon found = new ImageIcon("/Users/aldos/Downloads/found.png");
    /**
     * Creates new form Wel_Admin
     */
    public Service_management() {
        initComponents();
        setLocationRelativeTo(null);
        loadServiceData();


    }
    private String buildServiceDescription(String serviceType, int duration, int quantity) {

    String type = serviceType.toLowerCase().trim();

    if (type.contains("sandwich")) {
        return "Food Service: Sandwich (x" + quantity + ")";
    }

    if (type.contains("pizza")) {
        return "Food Service: Pizza (x" + quantity + ")";
    }

    if (type.contains("pasta")) {
        return "Food Service: Pasta (x" + quantity + ")";
    }

    if (type.contains("burger")) {
        return "Food Service: Burger (x" + quantity + ")";
    }

    if (type.contains("massage")) {
        return "Spa Service: Massage (" + duration + " min)";
    }

    if (type.contains("body scrub") || type.contains("scrub")) {
        return "Spa Service: Body Scrub (" + duration + " min)";
    }

    if (type.contains("facial")) {
        return "Spa Service: Facial";
    }

    if (type.contains("sauna")) {
        return "Spa Service: Sauna (" + duration + " min)";
    }

    if (type.contains("gym")) {
        return "Gym Service (" + duration + " hours)";
    }

    return "Service: " + serviceType + " (x" + quantity + ")";
}

private void addRevenueRecord(String serviceType, int duration, int quantity, double price) {

    try (Connection conn = DriverManager.getConnection(
            "jdbc:derby://localhost:1527/hotel_db", System.getenv("DREAM_HOTEL_DB_USER"), System.getenv("DREAM_HOTEL_DB_PASSWORD"))) {

        String description = buildServiceDescription(serviceType, duration, quantity);

        String sql = """
            INSERT INTO Revenue (CheckInDate, CheckOutDate, Description, Amount)
            VALUES (CURRENT_DATE, CURRENT_DATE, ?, ?)
        """;

        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, description);
        stmt.setDouble(2, price);
        stmt.executeUpdate();
        stmt.close();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Revenue Insert Error:\n" + e.getMessage());
        e.printStackTrace();
    }
}
private void updateRevenueRecord(
        String oldServiceType, int oldDuration, int oldQuantity, double oldPrice,
        String newServiceType, int newDuration, int newQuantity, double newPrice) {

    try (Connection conn = DriverManager.getConnection(
            "jdbc:derby://localhost:1527/hotel_db", System.getenv("DREAM_HOTEL_DB_USER"), System.getenv("DREAM_HOTEL_DB_PASSWORD"))) {

        String oldDesc = buildServiceDescription(oldServiceType, oldDuration, oldQuantity);
        String newDesc = buildServiceDescription(newServiceType, newDuration, newQuantity);

        String sql = """
            UPDATE Revenue
            SET Description = ?, Amount = ?
            WHERE Description = ? AND Amount = ?
        """;

        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, newDesc);
        stmt.setDouble(2, newPrice);
        stmt.setString(3, oldDesc);
        stmt.setDouble(4, oldPrice);

        stmt.executeUpdate();
        stmt.close();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Revenue Update Error:\n" + e.getMessage());
        e.printStackTrace();
    }
}

private void deleteRevenueRecord(String serviceType, int duration, int quantity) {

    try (Connection conn = DriverManager.getConnection(
            "jdbc:derby://localhost:1527/hotel_db", System.getenv("DREAM_HOTEL_DB_USER"), System.getenv("DREAM_HOTEL_DB_PASSWORD"))) {

        String description = buildServiceDescription(serviceType, duration, quantity);

        String sql = "DELETE FROM Revenue WHERE Description = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, description);
        stmt.executeUpdate();
        stmt.close();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Revenue Delete Error:\n" + e.getMessage());
        e.printStackTrace();
    }
}


   public void loadServiceData() {
    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
    model.setRowCount(0); 

    try {
        String url = "jdbc:derby://localhost:1527/hotel_db";
        String user = System.getenv("DREAM_HOTEL_DB_USER");
        String password = System.getenv("DREAM_HOTEL_DB_PASSWORD");

        Connection conn = DriverManager.getConnection(url, user, password);

        String sql = """
            SELECT RoomNumber, ServiceType, NationalID, Duration, Quantity, Price
            FROM GuestServices
            ORDER BY RoomNumber
        """;

        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            int roomNo = rs.getInt("RoomNumber");
            String type = rs.getString("ServiceType");
            String nid = rs.getString("NationalID");
            int duration = rs.getInt("Duration");
            int quantity = rs.getInt("Quantity");
            double price = rs.getDouble("Price");

            model.addRow(new Object[]{
            roomNo, 
            nid, 
            type, 
            duration, 
            quantity, 
            price + " SAR"});}


        rs.close();
        stmt.close();
        conn.close();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error loading services: " + e.getMessage());
        e.printStackTrace();
    }
}
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        Back = new javax.swing.JButton();
        add = new javax.swing.JButton();
        delete = new javax.swing.JButton();
        update = new javax.swing.JButton();
        availableRooms = new javax.swing.JLabel();
        header = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(255, 240, 178));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Room Number", "National ID", "Service Type", "Duration", "Quantity", "Price"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jPanel2.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(68, 31, 590, 266));

        Back.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        Back.setText("Back");
        Back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BackActionPerformed(evt);
            }
        });
        jPanel2.add(Back, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 324, 130, 40));

        add.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        add.setText("Add");
        add.setToolTipText("Add Service");
        add.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addActionPerformed(evt);
            }
        });
        jPanel2.add(add, new org.netbeans.lib.awtextra.AbsoluteConstraints(713, 89, 170, 40));

        delete.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        delete.setText("Delete");
        delete.setToolTipText("Delete Service");
        delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteActionPerformed(evt);
            }
        });
        jPanel2.add(delete, new org.netbeans.lib.awtextra.AbsoluteConstraints(713, 147, 170, 40));

        update.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        update.setText("Update");
        update.setToolTipText("Update Service");
        update.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateActionPerformed(evt);
            }
        });
        jPanel2.add(update, new org.netbeans.lib.awtextra.AbsoluteConstraints(713, 205, 170, 40));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 180, 940, 380));

        availableRooms.setFont(new java.awt.Font("Times New Roman", 1, 36)); // NOI18N
        availableRooms.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/service_managment.png"))); // NOI18N
        jPanel1.add(availableRooms, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 50, 760, 70));

        header.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/header.png"))); // NOI18N
        jPanel1.add(header, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 950, 180));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 940, 560));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackActionPerformed
    Wel_Admin WelcomeA = new Wel_Admin(); 
    WelcomeA.setVisible(true);          
    this.dispose();
    }//GEN-LAST:event_BackActionPerformed

    private void addActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addActionPerformed
    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();

    try {
        String roomStr = JOptionPane.showInputDialog("Enter Room Number:");
        if (roomStr == null || roomStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Room Number is required.",
                    "Input Error", JOptionPane.ERROR_MESSAGE, invalidInputA);
            return;
        }
        int roomNumber = Integer.parseInt(roomStr);

        String nationalID = JOptionPane.showInputDialog("Enter Guest National ID:");
        if (nationalID == null || nationalID.isEmpty()) {
            JOptionPane.showMessageDialog(this, "National ID is required.",
                    "Input Error", JOptionPane.ERROR_MESSAGE, invalidInputA);
            return;
        }

        String serviceType = JOptionPane.showInputDialog("Enter Service Type:");
        if (serviceType == null || serviceType.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Service Type is required.",
                    "Input Error", JOptionPane.ERROR_MESSAGE, blankInput);
            return;
        }
        if (!serviceType.matches("[a-zA-Z ]+")) {
            JOptionPane.showMessageDialog(this,
                    "Service Type must contain only letters.",
                    "Invalid Input", JOptionPane.WARNING_MESSAGE, invalidInputA);
            return;
        }

        String durationStr = JOptionPane.showInputDialog("Enter Duration (minutes):");
        int duration = Integer.parseInt(durationStr);

        String quantityStr = JOptionPane.showInputDialog("Enter Quantity:");
        int quantity = Integer.parseInt(quantityStr);

        String priceStr = JOptionPane.showInputDialog("Enter Price:");
        double price = Double.parseDouble(priceStr);

        Connection conn = DriverManager.getConnection(
                "jdbc:derby://localhost:1527/hotel_db", System.getenv("DREAM_HOTEL_DB_USER"), System.getenv("DREAM_HOTEL_DB_PASSWORD"));

        String sqlGuest = "SELECT COUNT(*) FROM Guests WHERE NationalID = ?";
        PreparedStatement stGuest = conn.prepareStatement(sqlGuest);
        stGuest.setString(1, nationalID);
        ResultSet rsGuest = stGuest.executeQuery();
        rsGuest.next();

        if (rsGuest.getInt(1) == 0) {
            JOptionPane.showMessageDialog(this,
                    "National ID not found in Guests table.",
                    "Invalid ID", JOptionPane.WARNING_MESSAGE, notFound);
            conn.close();
            return;
        }

        String sqlRes = """
            SELECT COUNT(*) FROM GuestReservations 
            WHERE NationalID = ? AND RoomNumber = ?
        """;

        PreparedStatement stRes = conn.prepareStatement(sqlRes);
        stRes.setString(1, nationalID);
        stRes.setInt(2, roomNumber);
        ResultSet rsRes = stRes.executeQuery();
        rsRes.next();

        if (rsRes.getInt(1) == 0) {
            JOptionPane.showMessageDialog(this,
                    "This room is NOT reserved by this guest!",
                    "Room Error", JOptionPane.WARNING_MESSAGE, invalidInputA);
            conn.close();
            return;
        }

        String sqlInsert = """
            INSERT INTO GuestServices 
            (RoomNumber, NationalID, ServiceType, Duration, Quantity, Price)
            VALUES (?, ?, ?, ?, ?, ?)
        """;

        PreparedStatement stmt = conn.prepareStatement(sqlInsert);
        stmt.setInt(1, roomNumber);
        stmt.setString(2, nationalID);
        stmt.setString(3, serviceType);
        stmt.setInt(4, duration);
        stmt.setInt(5, quantity);
        stmt.setDouble(6, price);

        stmt.executeUpdate();
        stmt.close();
        conn.close();

        model.addRow(new Object[]{
            roomNumber,
            nationalID,
            serviceType,
            duration,
            quantity,
            price + " SAR"
        });
addRevenueRecord(serviceType, duration, quantity, price);

        JOptionPane.showMessageDialog(this,
                "Service added successfully!",
                "SUCCESS", JOptionPane.INFORMATION_MESSAGE, validInput);

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
                "Error adding service:\n" + e.getMessage(),
                "ERROR", JOptionPane.ERROR_MESSAGE, invalidInputG);
        e.printStackTrace();
   
    
    }    }//GEN-LAST:event_addActionPerformed

    private void deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteActionPerformed
    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
    int selectedRow = jTable1.getSelectedRow();

    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this,
                "Please select a service to delete.",
                "Selection Required", JOptionPane.WARNING_MESSAGE, blankInput);
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete this service?",
            "Confirm Delete", JOptionPane.YES_NO_OPTION);

    if (confirm != JOptionPane.YES_OPTION) {
        return;
    }

    try {
        int roomNumber = Integer.parseInt(model.getValueAt(selectedRow, 0).toString());
        String nationalID = model.getValueAt(selectedRow, 1).toString();
        String serviceType = model.getValueAt(selectedRow, 2).toString();
        int duration = Integer.parseInt(model.getValueAt(selectedRow, 3).toString());
        int quantity = Integer.parseInt(model.getValueAt(selectedRow, 4).toString());

        Connection conn = DriverManager.getConnection(
                "jdbc:derby://localhost:1527/hotel_db", System.getenv("DREAM_HOTEL_DB_USER"), System.getenv("DREAM_HOTEL_DB_PASSWORD"));

        String sql = """
            DELETE FROM GuestServices 
            WHERE RoomNumber = ? 
              AND NationalID = ? 
              AND ServiceType = ?
              AND Duration = ?
              AND Quantity = ?
        """;

        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, roomNumber);
        pstmt.setString(2, nationalID);
        pstmt.setString(3, serviceType);
        pstmt.setInt(4, duration);
        pstmt.setInt(5, quantity);

        int deleted = pstmt.executeUpdate();
        pstmt.close();
        conn.close();

        if (deleted > 0) {

            deleteRevenueRecord(serviceType, duration, quantity);

            model.removeRow(selectedRow);

            JOptionPane.showMessageDialog(this,
                    "Service deleted successfully!",
                    "SUCCESS", JOptionPane.INFORMATION_MESSAGE, validInput);

        } else {
            JOptionPane.showMessageDialog(this,
                    "No matching service found to delete.",
                    "NOT FOUND", JOptionPane.INFORMATION_MESSAGE, notFound);
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
                "Error deleting service:\n" + e.getMessage(),
                "ERROR", JOptionPane.ERROR_MESSAGE, invalidInputA);
        e.printStackTrace();
   
   
    }    }//GEN-LAST:event_deleteActionPerformed

    private void updateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateActionPerformed
    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
    int selectedRow = jTable1.getSelectedRow();

    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this,
                "Please select a service to update.",
                "Selection Required", JOptionPane.WARNING_MESSAGE, blankInput);
        return;
    }

    try {
        int oldRoomNumber = Integer.parseInt(model.getValueAt(selectedRow, 0).toString());
        String nationalID = model.getValueAt(selectedRow, 1).toString(); 
        String oldServiceType = model.getValueAt(selectedRow, 2).toString();
        int oldDuration = Integer.parseInt(model.getValueAt(selectedRow, 3).toString());
        int oldQuantity = Integer.parseInt(model.getValueAt(selectedRow, 4).toString());
        double oldPrice = Double.parseDouble(model.getValueAt(selectedRow, 5).toString().replace(" SAR", "").trim());

        String newRoomStr = JOptionPane.showInputDialog("Enter new Room Number:", oldRoomNumber);
        String newServiceType = JOptionPane.showInputDialog("Enter new Service Type:", oldServiceType);
        String newDurationStr = JOptionPane.showInputDialog("Enter new Duration:", oldDuration);
        String newQuantityStr = JOptionPane.showInputDialog("Enter new Quantity:", oldQuantity);
        String newPriceStr = JOptionPane.showInputDialog("Enter new Price:", oldPrice);

        int newRoom = Integer.parseInt(newRoomStr);
        int newDuration = Integer.parseInt(newDurationStr);
        int newQuantity = Integer.parseInt(newQuantityStr);
        double newPrice = Double.parseDouble(newPriceStr);

        Connection conn = DriverManager.getConnection(
                "jdbc:derby://localhost:1527/hotel_db", System.getenv("DREAM_HOTEL_DB_USER"), System.getenv("DREAM_HOTEL_DB_PASSWORD"));

        String sql = """
            UPDATE GuestServices 
            SET RoomNumber = ?, ServiceType = ?, Duration = ?, Quantity = ?, Price = ?
            WHERE RoomNumber = ? AND NationalID = ? AND ServiceType = ?
            AND Duration = ? AND Quantity = ? AND Price = ?
        """;

        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, newRoom);
        pstmt.setString(2, newServiceType);
        pstmt.setInt(3, newDuration);
        pstmt.setInt(4, newQuantity);
        pstmt.setDouble(5, newPrice);

        pstmt.setInt(6, oldRoomNumber);
        pstmt.setString(7, nationalID);
        pstmt.setString(8, oldServiceType);
        pstmt.setInt(9, oldDuration);
        pstmt.setInt(10, oldQuantity);
        pstmt.setDouble(11, oldPrice);

        int updated = pstmt.executeUpdate();
        pstmt.close();
        conn.close();

        if (updated > 0) {
            model.setValueAt(newRoom, selectedRow, 0);
            model.setValueAt(nationalID, selectedRow, 1);
            model.setValueAt(newServiceType, selectedRow, 2);
            model.setValueAt(newDuration, selectedRow, 3);
            model.setValueAt(newQuantity, selectedRow, 4);
            model.setValueAt(newPrice + " SAR", selectedRow, 5);

            JOptionPane.showMessageDialog(this,
                    "Service updated successfully!",
                    "SUCCESS", JOptionPane.INFORMATION_MESSAGE, validInput);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Failed to update service.",
                    "ERROR", JOptionPane.ERROR_MESSAGE, invalidInputA);
        }
        
updateRevenueRecord(
    oldServiceType, oldDuration, oldQuantity, oldPrice,
    newServiceType, newDuration, newQuantity, newPrice
);

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
                "Error updating service:\n" + e.getMessage(),
                "ERROR", JOptionPane.ERROR_MESSAGE, invalidInputG);
        e.printStackTrace();
  
    }    }//GEN-LAST:event_updateActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Service_management.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Service_management.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Service_management.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Service_management.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Service_management().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Back;
    private javax.swing.JButton add;
    private javax.swing.JLabel availableRooms;
    private javax.swing.JButton delete;
    private javax.swing.JLabel header;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JButton update;
    // End of variables declaration//GEN-END:variables
}
