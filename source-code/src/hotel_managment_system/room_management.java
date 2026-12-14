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


public class room_management extends javax.swing.JFrame {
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
    public room_management() {
        initComponents();
        setLocationRelativeTo(null);
        loadRoomData();
    }
    private boolean isEmpty(String value, String fieldName, ImageIcon icon) {
    if (value == null || value.trim().isEmpty()) {
        JOptionPane.showMessageDialog(this,
                fieldName + " is required.",
                "Input Error",
                JOptionPane.ERROR_MESSAGE,
                icon);
        return true;
    }
    return false;
}

private boolean isNotNumber(String value, String fieldName, ImageIcon icon) {
    try {
        Double.parseDouble(value);
        return false;
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
                fieldName + " must be a valid number.",
                "Invalid Input",
                JOptionPane.WARNING_MESSAGE,
                icon);
        return true;
    }
}

private boolean isNotLetters(String value, String fieldName, ImageIcon icon) {
    if (!value.matches("[a-zA-Z ]+")) {
        JOptionPane.showMessageDialog(this,
                fieldName + " must contain only letters.",
                "Invalid Input",
                JOptionPane.WARNING_MESSAGE,
                icon);
        return true;
    }
    return false;
}

    private String buildRoomDescription(int roomNumber, String roomType) {
    return "Room Booking " + roomNumber + " (" + roomType + ")";
}
private void updateRoomRevenue(int roomNumber, String oldType, String newType,
                               double oldPrice, double newPrice) {

    try (Connection conn = DriverManager.getConnection(
            "jdbc:derby://localhost:1527/hotel_db", System.getenv("DREAM_HOTEL_DB_USER"), System.getenv("DREAM_HOTEL_DB_PASSWORD"))) {

        String oldDesc = buildRoomDescription(roomNumber, oldType);
        String newDesc = buildRoomDescription(roomNumber, newType);

        String sql = """
            UPDATE Revenue 
            SET Description = ?, Amount = ?
            WHERE Description = ? AND Amount = ?
        """;

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, newDesc);
        ps.setDouble(2, newPrice);
        ps.setString(3, oldDesc);
        ps.setDouble(4, oldPrice);

        ps.executeUpdate();
        ps.close();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Revenue Update Error:\n" + e.getMessage());
        e.printStackTrace();
    }
}
private void deleteRoomRevenue(int roomNumber, String roomType) {
    try (Connection conn = DriverManager.getConnection(
            "jdbc:derby://localhost:1527/hotel_db", System.getenv("DREAM_HOTEL_DB_USER"), System.getenv("DREAM_HOTEL_DB_PASSWORD"))) {

        String description = buildRoomDescription(roomNumber, roomType);

        String sql = "DELETE FROM Revenue WHERE Description = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, description);

        ps.executeUpdate();
        ps.close();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Revenue Delete Error:\n" + e.getMessage());
        e.printStackTrace();
    }
}

public void loadRoomData() {
    DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
    model.setRowCount(0); 
    try {
        String url = "jdbc:derby://localhost:1527/hotel_db"; 
        String user = System.getenv("DREAM_HOTEL_DB_USER"); 
        String password = System.getenv("DREAM_HOTEL_DB_PASSWORD"); 

        Connection conn = DriverManager.getConnection(url, user, password);
        Statement stmt = conn.createStatement();
        String sql = "SELECT RoomNumber, RoomType, RoomState, Price FROM Rooms";
        ResultSet rs = stmt.executeQuery(sql);

        while (rs.next()) {
            int roomNo = rs.getInt("RoomNumber");
            String type = rs.getString("RoomType");
            String isAvailable = rs.getString("RoomState");
            double price = rs.getDouble("Price");


            model.addRow(new Object[]{roomNo, type, isAvailable, price + " SAR"});
        }

        rs.close();
        stmt.close();
        conn.close();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error loading room data: " + e.getMessage());
        e.printStackTrace();}}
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
        Back = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        add = new javax.swing.JButton();
        delete = new javax.swing.JButton();
        update = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        availableRooms = new javax.swing.JLabel();
        header = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(255, 240, 178));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Back.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        Back.setText("Back");
        Back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BackActionPerformed(evt);
            }
        });
        jPanel2.add(Back, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 324, 130, 40));

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Room Number", "Room Type", "State", "Price"
            }
        ));
        jScrollPane2.setViewportView(jTable2);

        jPanel2.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(84, 37, 549, 251));

        add.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        add.setText("Add");
        add.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addActionPerformed(evt);
            }
        });
        jPanel2.add(add, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 75, 200, 40));

        delete.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        delete.setText("Delete");
        delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteActionPerformed(evt);
            }
        });
        jPanel2.add(delete, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 125, 200, 40));

        update.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        update.setText("Update");
        update.setToolTipText("Update Room");
        update.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateActionPerformed(evt);
            }
        });
        jPanel2.add(update, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 177, 200, 40));

        jButton4.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        jButton4.setText("Guest Information");
        jButton4.setToolTipText("See Guest Information");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 229, 200, 40));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 180, 940, 380));

        availableRooms.setFont(new java.awt.Font("Times New Roman", 1, 36)); // NOI18N
        availableRooms.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/room_managment.png"))); // NOI18N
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
    try {
        String roomNumStr = JOptionPane.showInputDialog("Enter Room Number:");
        String type = JOptionPane.showInputDialog("Enter Room Type:");
        String state = JOptionPane.showInputDialog("Enter Room State:");
        String priceStr = JOptionPane.showInputDialog("Enter Price:");

        
        if (!type.matches("[a-zA-Z ]+")) {
            JOptionPane.showMessageDialog(this, "Room Type must contain only letters.",
                    "Selection Required", JOptionPane.WARNING_MESSAGE, invalidInputA);
            return;
        }

        if (!state.matches("[a-zA-Z ]+")) {
            JOptionPane.showMessageDialog(this, "Room State must contain only letters.",
                    "Selection Required", JOptionPane.WARNING_MESSAGE, invalidInputA);
            return;
        }

        int roomNum = Integer.parseInt(roomNumStr);
        double price = Double.parseDouble(priceStr);

      
        String url = "jdbc:derby://localhost:1527/hotel_db";
        String user = System.getenv("DREAM_HOTEL_DB_USER");
        String password = System.getenv("DREAM_HOTEL_DB_PASSWORD");

        Connection conn = DriverManager.getConnection(url, user, password);
        String sql = "INSERT INTO Rooms (RoomNumber, RoomType, RoomState, Price) VALUES (?, ?, ?, ?)";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, roomNum);
        pstmt.setString(2, type);
        pstmt.setString(3, state);
        pstmt.setDouble(4, price);
        pstmt.executeUpdate();
        pstmt.close();
        conn.close();

       
        DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
        model.addRow(new Object[]{roomNum, type, state, price + " SAR"});

        JOptionPane.showMessageDialog(this, "Room added successfully!");

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Please enter valid numbers for Room Number and Price.",
                "Invalid Input", JOptionPane.WARNING_MESSAGE, invalidInputA);
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error adding room: " + e.getMessage());
        e.printStackTrace();
    }         }//GEN-LAST:event_addActionPerformed

    private void deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteActionPerformed

    DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
    int selectedRow = jTable2.getSelectedRow();

    if (selectedRow < 0) {
        JOptionPane.showMessageDialog(this, 
                "Please select a room to delete.",
                "Selection Required", 
                JOptionPane.WARNING_MESSAGE, 
                blankInput);
        return;
    }

    int roomNumber = Integer.parseInt(model.getValueAt(selectedRow, 0).toString());
    String roomType = model.getValueAt(selectedRow, 1).toString();

    int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this room?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
    );

    if (confirm != JOptionPane.YES_OPTION) return;

    try {
        Connection conn = DriverManager.getConnection(
                "jdbc:derby://localhost:1527/hotel_db", System.getenv("DREAM_HOTEL_DB_USER"), System.getenv("DREAM_HOTEL_DB_PASSWORD"));

        String sql = "DELETE FROM Rooms WHERE RoomNumber = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, roomNumber);

        int affected = pstmt.executeUpdate();
        pstmt.close();
        conn.close();

        if (affected > 0) {

            deleteRoomRevenue(roomNumber, roomType);

            model.removeRow(selectedRow);

            JOptionPane.showMessageDialog(this,
                    "Room deleted successfully.",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE,
                    validInput);

        } else {
            JOptionPane.showMessageDialog(this,
                    "Room not found in the database.",
                    "Not Found",
                    JOptionPane.WARNING_MESSAGE,
                    notFound);
        }

    } 
    catch (java.sql.SQLIntegrityConstraintViolationException fkError) {
        JOptionPane.showMessageDialog(
                this,
                "This room cannot be deleted because it is currently reserved\n", "Cannot Delete Room",
                JOptionPane.WARNING_MESSAGE,
                invalidInputG
        );
    }
    catch (Exception e) {
        JOptionPane.showMessageDialog(this,
                "An error occurred while deleting the room:\n" + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE,
                invalidInputG);
        e.printStackTrace();
  

    }    }//GEN-LAST:event_deleteActionPerformed

    private void updateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateActionPerformed

    DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
    int selectedRow = jTable2.getSelectedRow();

    if (selectedRow < 0) {
        JOptionPane.showMessageDialog(this, "Please select a room to update.",
                "Selection Required", JOptionPane.WARNING_MESSAGE, blankInput);
        return;
    }

    try {
        int oldRoomNumber = Integer.parseInt(model.getValueAt(selectedRow, 0).toString());
        String oldType = model.getValueAt(selectedRow, 1).toString();
        double oldPrice = Double.parseDouble(model.getValueAt(selectedRow, 3).toString().replace(" SAR", ""));

        String newRoomStr = JOptionPane.showInputDialog("Enter new Room Number:", oldRoomNumber);
        String newType = JOptionPane.showInputDialog("Enter new Room Type:", oldType);
        String newState = JOptionPane.showInputDialog("Enter new Room State:", model.getValueAt(selectedRow, 2));
        String newPriceStr = JOptionPane.showInputDialog("Enter new Price:", oldPrice);

        int newRoom = Integer.parseInt(newRoomStr);
        double newPrice = Double.parseDouble(newPriceStr);

        Connection conn = DriverManager.getConnection(
                "jdbc:derby://localhost:1527/hotel_db", System.getenv("DREAM_HOTEL_DB_USER"), System.getenv("DREAM_HOTEL_DB_PASSWORD"));

        String sql = "UPDATE Rooms SET RoomNumber=?, RoomType=?, RoomState=?, Price=? WHERE RoomNumber=?";
        PreparedStatement pstmt = conn.prepareStatement(sql);

        pstmt.setInt(1, newRoom);
        pstmt.setString(2, newType);
        pstmt.setString(3, newState);
        pstmt.setDouble(4, newPrice);
        pstmt.setInt(5, oldRoomNumber);

        int affected = pstmt.executeUpdate();
        pstmt.close();
        conn.close();

        if (affected > 0) {

            updateRoomRevenue(oldRoomNumber, oldType, newType, oldPrice, newPrice);

            model.setValueAt(newRoom, selectedRow, 0);
            model.setValueAt(newType, selectedRow, 1);
            model.setValueAt(newState, selectedRow, 2);
            model.setValueAt(newPrice + " SAR", selectedRow, 3);

            JOptionPane.showMessageDialog(this, "Room updated successfully.",
                    "SUCCESS", JOptionPane.INFORMATION_MESSAGE, validInput);
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error updating room:\n" + e.getMessage());
        e.printStackTrace();
    
    }    }//GEN-LAST:event_updateActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
    DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
    int selectedRow = jTable2.getSelectedRow();

    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select a room first.","NO INPUT ERROR",JOptionPane.INFORMATION_MESSAGE,blankInput);
        return;
    }

    int roomNumber = Integer.parseInt(model.getValueAt(selectedRow, 0).toString());

    try {
        String url = "jdbc:derby://localhost:1527/hotel_db";
        String user = System.getenv("DREAM_HOTEL_DB_USER");
        String password = System.getenv("DREAM_HOTEL_DB_PASSWORD");

        Connection conn = DriverManager.getConnection(url, user, password);
        String sql = "SELECT G.NationalID, G.FullName, G.PhoneNumber, G.Password " +
                     "FROM Guests G JOIN GUESTRESERVATIONS B ON G.NationalID = B.NationalID " +
                     "WHERE B.RoomNumber = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, roomNumber);
        ResultSet rs = pstmt.executeQuery();

        if (rs.next()) {
            Guest_info guestInfoPage = new Guest_info();
            guestInfoPage.setGuestInfo(
                rs.getString("NationalID"),
                rs.getString("FullName"),
                rs.getString("PhoneNumber"),
                rs.getString("Password")
            );
            guestInfoPage.setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "No guest found for this room.","NO RECORDS",JOptionPane.INFORMATION_MESSAGE,notFound);
        }

        rs.close();
        pstmt.close();
        conn.close();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error loading guest info: " + e.getMessage());
        e.printStackTrace();
    }

    }//GEN-LAST:event_jButton4ActionPerformed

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
            java.util.logging.Logger.getLogger(room_management.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(room_management.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(room_management.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(room_management.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

                  /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new room_management().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Back;
    private javax.swing.JButton add;
    private javax.swing.JLabel availableRooms;
    private javax.swing.JButton delete;
    private javax.swing.JLabel header;
    private javax.swing.JButton jButton4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable2;
    private javax.swing.JButton update;
    // End of variables declaration//GEN-END:variables
}