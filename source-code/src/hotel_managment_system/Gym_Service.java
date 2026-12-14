package hotel_managment_system;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Gym_Service extends javax.swing.JFrame {

    ImageIcon invalidDate = new ImageIcon("/Users/aldos/Downloads/invalidDate.png");
    ImageIcon invalidInputA = new ImageIcon("/Users/aldos/Downloads/invalidInputA.png");
    ImageIcon invalidInputG = new ImageIcon("/Users/aldos/Downloads/invalidInputG.png");
    ImageIcon validInput = new ImageIcon("/Users/aldos/Downloads/validInput.png");
    ImageIcon blankInput = new ImageIcon("/Users/aldos/Downloads/blankInput.png");
    ImageIcon notFound = new ImageIcon("/Users/aldos/Downloads/notFound.png");
    ImageIcon found = new ImageIcon("/Users/aldos/Downloads/found.png");
    
    public Gym_Service() {
        initComponents();
        setLocationRelativeTo(null);
    }
private String buildGymDescription(int hours) {
    return "Gym Service (" + hours + " hours)";
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        back = new javax.swing.JButton();
        choose = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        header = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(255, 240, 178));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel3.setText("Enter duration in hours");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 130, 300, -1));

        jTextField1.setToolTipText("Enter Duration in hours the limit is 10 huors");
        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });
        jPanel2.add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 205, 240, 30));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/Girl gym.png"))); // NOI18N
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 35, -1, -1));

        back.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        back.setText("Back");
        back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backActionPerformed(evt);
            }
        });
        jPanel2.add(back, new org.netbeans.lib.awtextra.AbsoluteConstraints(14, 319, 130, 40));

        choose.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        choose.setText("Choose");
        choose.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chooseActionPerformed(evt);
            }
        });
        jPanel2.add(choose, new org.netbeans.lib.awtextra.AbsoluteConstraints(789, 319, 130, 40));

        jLabel4.setFont(new java.awt.Font("Times New Roman", 2, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 51, 255));
        jLabel4.setText("1 Hour = 10 SAR");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 170, -1, -1));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 180, 940, 380));

        jLabel2.setFont(new java.awt.Font("Times New Roman", 1, 36)); // NOI18N
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/Book GYM Access.png"))); // NOI18N
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 50, 690, 80));

        header.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/header.png"))); // NOI18N
        jPanel1.add(header, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 950, 180));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 940, 560));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void backActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backActionPerformed
Book_Service bookService = new Book_Service(); 
bookService.setVisible(true);           
this.dispose();
    }//GEN-LAST:event_backActionPerformed

    private void chooseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chooseActionPerformed
String input = jTextField1.getText().trim();

        if (input.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Oops! You didn’t type anything. Please try again", "NO INPUT ERROR",
                    JOptionPane.INFORMATION_MESSAGE, blankInput);
            jTextField1.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.RED));
            return;
        }

        try {
            int hours = Integer.parseInt(input);

            if (hours <= 0 || hours > 10) {
                JOptionPane.showMessageDialog(this, "Please enter a number between 1 and 10.", "Invalid Duration",
                        JOptionPane.ERROR_MESSAGE, invalidInputG);
                jTextField1.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.RED));
                return;
            }

            int totalPrice = hours * 10;

            Connection conn = DriverManager.getConnection(
        "jdbc:derby://localhost:1527/hotel_db",
        System.getenv("DREAM_HOTEL_DB_USER"), System.getenv("DREAM_HOTEL_DB_PASSWORD")
);

        String sql = "INSERT INTO GuestServices "
                   + "(NationalID, RoomNumber, ServiceType, Duration, Quantity, Price) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, CurrentUser.getNationalID());
        ps.setInt(2, CurrentUser.getRoomNumber());
        ps.setString(3, "Gym");      
        ps.setInt(4, hours);       
        ps.setInt(5, 0);            
        ps.setDouble(6, totalPrice); 
        
        ps.executeUpdate();

String description = buildGymDescription(hours);
RevenueManager.addRevenue(description, totalPrice);

        ps.close();
        conn.close();


            JOptionPane.showMessageDialog(this,
                    "Duration Hours: " + hours + "\nTotal Price: " + totalPrice + " SAR",
                    "Booking Confirmed", JOptionPane.INFORMATION_MESSAGE, validInput);

            new Book_Service().setVisible(true);
            this.dispose();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid input, enter numbers only!!", "INPUT ERROR",
                    JOptionPane.INFORMATION_MESSAGE, invalidInputG);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage());
            e.printStackTrace();
    }    }//GEN-LAST:event_chooseActionPerformed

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
            java.util.logging.Logger.getLogger(Gym_Service.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Gym_Service.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Gym_Service.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Gym_Service.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Gym_Service().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton back;
    private javax.swing.JButton choose;
    private javax.swing.JLabel header;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables
}
