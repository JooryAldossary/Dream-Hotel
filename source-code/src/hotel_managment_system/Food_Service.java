package hotel_managment_system;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Food_Service extends javax.swing.JFrame {
    
    ImageIcon invalidDate = new ImageIcon("/Users/aldos/Downloads/invalidDate.png");
    ImageIcon invalidInputA = new ImageIcon("/Users/aldos/Downloads/invalidInputA.png");
    ImageIcon invalidInputG = new ImageIcon("/Users/aldos/Downloads/invalidInputG.png");
    ImageIcon validInput = new ImageIcon("/Users/aldos/Downloads/validInput.png");
    ImageIcon blankInput = new ImageIcon("/Users/aldos/Downloads/blankInput.png");
    ImageIcon notFound = new ImageIcon("/Users/aldos/Downloads/notFound.png");
    ImageIcon found = new ImageIcon("/Users/aldos/Downloads/found.png");
    private ButtonGroup foodGroup;

    public Food_Service() {
        initComponents();
        setLocationRelativeTo(null);

        foodGroup = new ButtonGroup();
        foodGroup.add(sandwich);
        foodGroup.add(pizza);
        foodGroup.add(pasta);
        foodGroup.add(burger);
    }
private String buildServiceDescription(String foodItem, int quantity) {

    String type = foodItem.toLowerCase();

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

    return "Food Service: " + foodItem + " (x" + quantity + ")";
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        header = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        sandwich = new javax.swing.JRadioButton();
        pizza = new javax.swing.JRadioButton();
        pasta = new javax.swing.JRadioButton();
        burger = new javax.swing.JRadioButton();
        quantityLabel = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        back = new javax.swing.JButton();
        choose = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/Order food.png"))); // NOI18N
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 50, 790, 80));

        header.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/header.png"))); // NOI18N
        jPanel1.add(header, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 950, 180));

        jPanel2.setBackground(new java.awt.Color(255, 240, 178));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        sandwich.setToolTipText("Sandwich");
        sandwich.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/sandwich (2) (1).png"))); // NOI18N
        sandwich.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sandwichActionPerformed(evt);
            }
        });
        jPanel2.add(sandwich, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 40, -1, 140));

        pizza.setToolTipText("Pizza");
        pizza.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/pizza (2) (1).png"))); // NOI18N
        pizza.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pizzaActionPerformed(evt);
            }
        });
        jPanel2.add(pizza, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 50, -1, 120));

        pasta.setToolTipText("Pasta");
        pasta.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/pasta (2) (1).png"))); // NOI18N
        pasta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pastaActionPerformed(evt);
            }
        });
        jPanel2.add(pasta, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 40, -1, 140));

        burger.setToolTipText("Burger");
        burger.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/burger (2) (1).png"))); // NOI18N
        burger.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                burgerActionPerformed(evt);
            }
        });
        jPanel2.add(burger, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 40, -1, 140));

        quantityLabel.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        quantityLabel.setText("Enter quantity");
        jPanel2.add(quantityLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 235, 200, -1));

        jTextField1.setColumns(10);
        jTextField1.setToolTipText("Enter Quantity");
        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });
        jPanel2.add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 235, 200, 30));

        back.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        back.setText("Back");
        back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backActionPerformed(evt);
            }
        });
        jPanel2.add(back, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 315, 130, 40));

        choose.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        choose.setText("Choose");
        choose.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chooseActionPerformed(evt);
            }
        });
        jPanel2.add(choose, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 315, 130, 40));

        jLabel3.setFont(new java.awt.Font("Times New Roman", 2, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(102, 51, 255));
        jLabel3.setText("45 SAR");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 180, 60, 30));

        jLabel4.setFont(new java.awt.Font("Times New Roman", 2, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 51, 255));
        jLabel4.setText("35 SAR");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 180, 60, 30));

        jLabel5.setFont(new java.awt.Font("Times New Roman", 2, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(102, 51, 255));
        jLabel5.setText("50 SAR");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 180, 60, 30));

        jLabel6.setFont(new java.awt.Font("Times New Roman", 2, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(102, 51, 255));
        jLabel6.setText("40 SAR");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 180, 60, 30));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 180, 940, 380));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 940, 560));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void sandwichActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sandwichActionPerformed
JOptionPane.showMessageDialog(this, 
        "You selected: Sandwich",
        "Selection Confirmed", 
        JOptionPane.INFORMATION_MESSAGE,
        found);
    }//GEN-LAST:event_sandwichActionPerformed

    private void pizzaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pizzaActionPerformed
JOptionPane.showMessageDialog(this, 
        "You selected: Pizza",
        "Selection Confirmed", 
        JOptionPane.INFORMATION_MESSAGE,
        found);
    }//GEN-LAST:event_pizzaActionPerformed

    private void pastaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pastaActionPerformed
JOptionPane.showMessageDialog(this, 
        "You selected: Pasta",
        "Selection Confirmed", 
        JOptionPane.INFORMATION_MESSAGE,
        found);
    }//GEN-LAST:event_pastaActionPerformed

    private void burgerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_burgerActionPerformed
JOptionPane.showMessageDialog(this, 
        "You selected: Burger",
        "Selection Confirmed", 
        JOptionPane.INFORMATION_MESSAGE,
        found);
    }//GEN-LAST:event_burgerActionPerformed

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void backActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backActionPerformed
Book_Service bookService = new Book_Service(); 
bookService.setVisible(true);           
this.dispose();
    }//GEN-LAST:event_backActionPerformed

    private void chooseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chooseActionPerformed
String Enter_quantity = jTextField1.getText().trim();

        if (!sandwich.isSelected() && !pizza.isSelected() && !pasta.isSelected() && !burger.isSelected()) {
            JOptionPane.showMessageDialog(this, "Please select a food item.",
                    "Selection Required", JOptionPane.WARNING_MESSAGE, blankInput);
            return;
        }

        if (Enter_quantity.isEmpty()) {
            ImageIcon noInputIcon1 = new ImageIcon("C:/Users/aldos/Downloads/didn’t type.png");
            JOptionPane.showMessageDialog(this, "Oops! You didn’t type anything. Please try again", "NO INPUT ERROR",
                    JOptionPane.INFORMATION_MESSAGE, blankInput);
            jTextField1.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.RED));
            return;
        }

        try {
            int quantity = Integer.parseInt(Enter_quantity);
            if (quantity <= 0 || quantity > 20) {
                JOptionPane.showMessageDialog(this, "Please enter a number between 1 and 20.", "Invalid Quantity",
                        JOptionPane.ERROR_MESSAGE, invalidInputG);
                jTextField1.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.RED));
                return;
            }

            String foodItem = "";
            int pricePerUnit = 0;

            if (sandwich.isSelected()) {
                foodItem = "Sandwich";
                pricePerUnit = 35;
            } else if (pizza.isSelected()) {
                foodItem = "Pizza";
                pricePerUnit = 50;
            } else if (pasta.isSelected()) {
                foodItem = "Pasta";
                pricePerUnit = 40;
            } else if (burger.isSelected()) {
                foodItem = "Burger";
                pricePerUnit = 45;
            }

            int totalPrice = quantity * pricePerUnit;

            Connection conn = DriverManager.getConnection(
        "jdbc:derby://localhost:1527/hotel_db", 
        System.getenv("DREAM_HOTEL_DB_USER"), System.getenv("DREAM_HOTEL_DB_PASSWORD")
);

            String sql = "INSERT INTO GuestServices (NationalID, RoomNumber, ServiceType, Duration, Quantity, Price) "
                       + "VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, CurrentUser.getNationalID());
            ps.setInt(2, CurrentUser.getRoomNumber());
            ps.setString(3, foodItem);
            ps.setInt(4, 0);         
            ps.setInt(5, quantity);   
            ps.setDouble(6, totalPrice);

            ps.executeUpdate();

String description = buildServiceDescription(foodItem, quantity);
RevenueManager.addRevenue(description, totalPrice);

            ps.close();
            conn.close();


            JOptionPane.showMessageDialog(this,"You ordered " + quantity + " " + foodItem + "(s).\nTotal Price: " + totalPrice + " SAR.",
            "Order Confirmed", JOptionPane.INFORMATION_MESSAGE, validInput);

            new Book_Service().setVisible(true);
            this.dispose();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number (no letters or symbols).",
                    "Invalid Input", JOptionPane.ERROR_MESSAGE, invalidInputG);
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
            java.util.logging.Logger.getLogger(Food_Service.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Food_Service.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Food_Service.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Food_Service.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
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
                new Food_Service().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton back;
    private javax.swing.JRadioButton burger;
    private javax.swing.JButton choose;
    private javax.swing.JLabel header;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JRadioButton pasta;
    private javax.swing.JRadioButton pizza;
    private javax.swing.JLabel quantityLabel;
    private javax.swing.JRadioButton sandwich;
    // End of variables declaration//GEN-END:variables
}
