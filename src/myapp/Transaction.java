package myapp;

import config.dbConnector;
import internalPages.InventoryPage;
import internalPages.BUYERPage;
import java.awt.Color;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.sql.SQLException;
import net.proteanit.sql.DbUtils;
import javax.swing.table.TableModel;


public class Transaction extends javax.swing.JFrame {
    public double unitPrice = 0;
    

   
    public Transaction() {
   
     
    initComponents(); 
    displayInventory();
    displayBuyers();
}
    public void close(){
    this.dispose();
    dashBoard dash = new dashBoard();
    dash.setVisible(true);
    // Change this from InventoryPage to TransactionPage
    internalPages.TransactionPage tp = new internalPages.TransactionPage();
    dash.maindesktop.add(tp).setVisible(true);
}
    
    int validateRegister(){
         int result;
        if(tag_type.getText().isEmpty() || stock_count.getText().isEmpty()){
            result = 0;
        }else{
            result = 1;
        }
        return result;
    }
    // Method to display Inventory Data
 public void displayInventory() {
    try {
        dbConnector dbc = new dbConnector();
        // Add 'price' to this line below!
        ResultSet rs = dbc.getData("SELECT product_id, tag_type, stock_count, price FROM tbl_inventory");
        inventory_table.setModel(DbUtils.resultSetToTableModel(rs));
        rs.close();
    } catch (SQLException ex) {
        System.out.println("Inventory Data Error: " + ex.getMessage());
    }
}
    // Method to display Buyer Data
    public void displayBuyers() {
        try {
            dbConnector dbc = new dbConnector();
            // Fetching just the ID and Name so it fits nicely on the transaction screen
            ResultSet rs = dbc.getData("SELECT s_id, s_fname, s_lname FROM tbl_buyer");
            buyer_table.setModel(DbUtils.resultSetToTableModel(rs));
            rs.close();
        } catch (SQLException ex) {
            System.out.println("Buyer Data Error: " + ex.getMessage());
        }
    }
    
        Color navcolor = new Color(255, 255, 0);
        Color headcolor = new Color(255, 255, 150);
        Color bodycolor = new Color(255, 255, 0);
        
      public String action;

    
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        close = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        add = new javax.swing.JPanel();
        st_label = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        tag_type = new javax.swing.JTextField();
        stock_count = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        product_id = new javax.swing.JTextField();
        stock_count1 = new javax.swing.JTextField();
        stock_count2 = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        buyer_table = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        inventory_table = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel1.setBackground(new java.awt.Color(255, 255, 153));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 204));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jPanel2.setLayout(null);

        jLabel1.setFont(new java.awt.Font("Century Gothic", 1, 24)); // NOI18N
        jLabel1.setText("TRANSACTION");
        jPanel2.add(jLabel1);
        jLabel1.setBounds(10, 10, 300, 40);

        close.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        close.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        close.setText("X");
        close.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                closeMouseClicked(evt);
            }
        });
        jPanel2.add(close);
        close.setBounds(1180, 10, 40, 40);

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1230, 60));

        jLabel6.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel6.setText("Product ID:");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 80, 120, 30));

        add.setBackground(new java.awt.Color(255, 255, 102));
        add.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        add.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                addMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                addMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                addMouseExited(evt);
            }
        });
        add.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        st_label.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        st_label.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        st_label.setText("ADD");
        st_label.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                st_labelMouseClicked(evt);
            }
        });
        add.add(st_label, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 11, 100, -1));

        jPanel1.add(add, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 380, 100, 40));

        jLabel7.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel7.setText("Egg Type:");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 120, 150, 30));

        tag_type.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        tag_type.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        tag_type.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        jPanel1.add(tag_type, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 120, 370, 30));

        stock_count.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        stock_count.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        stock_count.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        stock_count.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                stock_countActionPerformed(evt);
            }
        });
        stock_count.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                stock_countKeyReleased(evt);
            }
        });
        jPanel1.add(stock_count, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 270, 370, 30));

        jLabel10.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel10.setText("Total Price:");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 270, 140, 30));

        product_id.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        product_id.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        product_id.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        product_id.setEnabled(false);
        product_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                product_idActionPerformed(evt);
            }
        });
        jPanel1.add(product_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 80, 370, 30));

        stock_count1.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        stock_count1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        stock_count1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        stock_count1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                stock_count1KeyReleased(evt);
            }
        });
        jPanel1.add(stock_count1, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 170, 370, 30));

        stock_count2.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        stock_count2.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        stock_count2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        stock_count2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                stock_count2ActionPerformed(evt);
            }
        });
        jPanel1.add(stock_count2, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 220, 370, 30));

        jLabel12.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel12.setText("Buyer ID:");
        jPanel1.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 220, 140, 30));

        jLabel16.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel16.setText("Quantity:");
        jPanel1.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 170, 140, 30));

        buyer_table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        buyer_table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                buyer_tableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(buyer_table);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 110, 510, 180));

        inventory_table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        inventory_table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                inventory_tableMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(inventory_table);

        jPanel1.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 330, 510, 180));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/eggbackground.jpg"))); // NOI18N
        jLabel2.setText("jLabel1");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1230, 600));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void stock_countActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_stock_countActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_stock_countActionPerformed

    private void addMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_addMouseExited
        add.setBackground(navcolor);
    }//GEN-LAST:event_addMouseExited

    private void addMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_addMouseEntered
        add.setBackground(bodycolor);
    }//GEN-LAST:event_addMouseEntered

    private void addMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_addMouseClicked
                      
    if (action != null && action.equals("Add")) {
    // 1. Basic Validation: Check if fields are empty
    if (product_id.getText().isEmpty() || stock_count2.getText().isEmpty() || stock_count1.getText().isEmpty()) {
        JOptionPane.showMessageDialog(null, "Product ID, Buyer ID, and Quantity are required!");
    } else {
        try {
            dbConnector dbc = new dbConnector();

            String p_id = product_id.getText();   
            String b_id = stock_count2.getText(); // Assuming this is Buyer ID
            String qtyStr = stock_count1.getText();  
            String price = stock_count.getText(); 
            String egg_type = tag_type.getText();

            // 2. Numeric Validation: Prevent crashes if user types letters
            double qty = Double.parseDouble(qtyStr);
            int selectedRow = inventory_table.getSelectedRow();
            
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(null, "Please select an item from the inventory table first!");
                return;
            }

            // 3. Stock Check: Using the value from the UI table
            double currentStock = Double.parseDouble(inventory_table.getValueAt(selectedRow, 2).toString());
            if (qty > currentStock) {
                JOptionPane.showMessageDialog(null, "Insufficient Stock! Only " + currentStock + " left.");
                return;
            }

            // 4. Insert Transaction: Changed CURDATE() to DATE('now') for SQLite
            // Also wrapped values in single quotes to handle strings safely
            String transQuery = "INSERT INTO tbl_transaction (product_id, s_id, t_qty, t_amount, t_date) "
                              + "VALUES ('" + p_id + "', '" + b_id + "', '" + qty + "', '" + price + "', DATE('now'))";

            if (dbc.insertData(transQuery) == 1) {
                
                // 5. Update Inventory: Subtract the quantity
                String updateStockQuery = "UPDATE tbl_inventory SET stock_count = stock_count - " + qty + " WHERE product_id = '" + p_id + "'";
                dbc.updateData(updateStockQuery);

                // 6. Finalize: Show receipt, refresh UI, and close
                JOptionPane.showMessageDialog(null, "Transaction Completed!");
                generateAndPrintReceipt(p_id, b_id, egg_type, String.valueOf(qty), price);
                
                displayInventory(); // Refreshes the table to release any lingering read-locks
                close();
            }
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid input! Please enter numeric values for Quantity and Price.");
        }
    }
}





    }//GEN-LAST:event_addMouseClicked

    private void st_labelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_st_labelMouseClicked

    }//GEN-LAST:event_st_labelMouseClicked

    private void closeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_closeMouseClicked
        close();
    }//GEN-LAST:event_closeMouseClicked

    private void product_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_product_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_product_idActionPerformed

    private void stock_count2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_stock_count2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_stock_count2ActionPerformed

    private void inventory_tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_inventory_tableMouseClicked
                           
                                         
                                             
    int rowIndex = inventory_table.getSelectedRow();
    TableModel model = inventory_table.getModel();
    
    product_id.setText(model.getValueAt(rowIndex, 0).toString());
    tag_type.setText(model.getValueAt(rowIndex, 1).toString());
    
    // Ensure the index matches your 'price' column in the SQL query
    // Based on your displayInventory(), price is the 4th column (index 3)
    unitPrice = Double.parseDouble(model.getValueAt(rowIndex, 3).toString());
    
    // Trigger calculation immediately if quantity already exists
    stock_count1KeyReleased(null); 

    }//GEN-LAST:event_inventory_tableMouseClicked

    private void buyer_tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_buyer_tableMouseClicked
int rowIndex = buyer_table.getSelectedRow();
        TableModel model = buyer_table.getModel();
        
        // Auto-fill Buyer ID text field (stock_count2 is currently your Buyer ID field)
        stock_count2.setText(model.getValueAt(rowIndex, 0).toString());
            // TODO add your handling code here:
    }//GEN-LAST:event_buyer_tableMouseClicked

    private void stock_countKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_stock_countKeyReleased
                                        
    try {
        // Get quantity from the text field
        String qtyStr = stock_count1.getText();
        
        if (qtyStr.isEmpty()) {
            stock_count.setText("0.00");
        } else {
            double qty = Double.parseDouble(qtyStr);
            // Multiply quantity by the stored unitPrice
            double total = qty * unitPrice;
            
            // Display the result in the Total Price (stock_count) field
            stock_count.setText(String.format("%.2基礎", total));
        }
    } catch (NumberFormatException e) {
        // If user types letters instead of numbers
        stock_count.setText("Invalid Input");
    }
    // TODO add your handling code here:
    }//GEN-LAST:event_stock_countKeyReleased

    private void stock_count1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_stock_count1KeyReleased
                                  
    try {
        String qtyStr = stock_count1.getText();
        
        if (qtyStr.isEmpty()) {
            stock_count.setText("0.00");
        } else {
            double qty = Double.parseDouble(qtyStr);
            // Calculate total
            double total = qty * unitPrice;
            
            // Fix: Use "%.2f" for decimal formatting
            stock_count.setText(String.format("%.2f", total));
        }
    } catch (NumberFormatException e) {
        stock_count.setText("0.00"); // Reset if input is not a number
    }        

    }//GEN-LAST:event_stock_count1KeyReleased

    private void generateAndPrintReceipt(String prodId, String buyerId, String eggType, String qty, String total) {
    javax.swing.JTextArea receiptArea = new javax.swing.JTextArea();
    receiptArea.setEditable(false);
    // Monospaced font is MANDATORY for thermal printer alignment
    receiptArea.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12)); 
    
    StringBuilder receipt = new StringBuilder();
    
    // --- Header ---
    receipt.append(centerText("EggCellence"));
    receipt.append(centerText("Skina Japan"));
    receipt.append(centerText("Tel: 555-0198"));
    receipt.append("--------------------------------\n");
    
    // --- Transaction Info ---
    receipt.append(formatLine("Date:", java.time.LocalDate.now().toString()));
    receipt.append(formatLine("Buyer ID:", buyerId));
    receipt.append(formatLine("Product ID:", prodId));
    receipt.append("--------------------------------\n");
    
    // --- Items ---
    receipt.append("ITEM                 QTY   TOTAL\n");
    
    // Format the item row perfectly
    String itemColumn = eggType;
    String qtyColumn = qty;
    // We pad the qty slightly so it sits neatly in the middle
    String middleAndRight = String.format("%3s  %6s", qtyColumn, total); 
    
    receipt.append(formatLine(itemColumn, middleAndRight));
    receipt.append("\n");
    
    // --- Footer ---
    receipt.append("--------------------------------\n");
    receipt.append(formatLine("TOTAL DUE:", "P" + total)); // Change 'P' to your currency symbol
    receipt.append("================================\n");
    receipt.append(centerText("Thank you for your business!"));
    receipt.append(centerText("Please come again"));
    receipt.append("\n\n\n"); // Extra spaces to feed the paper out of the printer
        
    receiptArea.setText(receipt.toString());
    
    // Show preview and print (same as before)
    int printChoice = javax.swing.JOptionPane.showConfirmDialog(
        this, 
        new javax.swing.JScrollPane(receiptArea), 
        "Print Thermal Receipt?", 
        javax.swing.JOptionPane.YES_NO_OPTION,
        javax.swing.JOptionPane.PLAIN_MESSAGE
    );
    
    if (printChoice == javax.swing.JOptionPane.YES_OPTION) {
        try {
            boolean complete = receiptArea.print();
            if (complete) {
                javax.swing.JOptionPane.showMessageDialog(this, "Printing Complete!");
            }
        } catch (java.awt.print.PrinterException pe) {
            javax.swing.JOptionPane.showMessageDialog(this, "Printing failed: " + pe.getMessage());
        }
    }
}
    public static void main(String args[]) {
        
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Transaction().setVisible(true);
            }
        });
    }
    
    // Helper method to center text on a 32-character line
private String centerText(String text) {
    int lineWidth = 32;
    if (text.length() >= lineWidth) {
        return text.substring(0, lineWidth) + "\n";
    }
    int spaces = (lineWidth - text.length()) / 2;
    StringBuilder sb = new StringBuilder();
    for (int i = 0; i < spaces; i++) {
        sb.append(" ");
    }
    sb.append(text);
    return sb.toString() + "\n";
}

// Helper method to align text Left and Right (e.g., "Item       $10.00")
private String formatLine(String left, String right) {
    int lineWidth = 32;
    int spaces = lineWidth - left.length() - right.length();
    
    // If the item name is too long, truncate it so it doesn't break the layout
    if (spaces < 1) {
        left = left.substring(0, lineWidth - right.length() - 3) + ".. ";
        spaces = 0;
    }
    
    StringBuilder sb = new StringBuilder(left);
    for (int i = 0; i < spaces; i++) {
        sb.append(" ");
    }
    sb.append(right);
    return sb.toString() + "\n";
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JPanel add;
    private javax.swing.JTable buyer_table;
    public javax.swing.JLabel close;
    private javax.swing.JTable inventory_table;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    public javax.swing.JTextField product_id;
    public javax.swing.JLabel st_label;
    public javax.swing.JTextField stock_count;
    public javax.swing.JTextField stock_count1;
    public javax.swing.JTextField stock_count2;
    public javax.swing.JTextField tag_type;
    // End of variables declaration//GEN-END:variables
}
