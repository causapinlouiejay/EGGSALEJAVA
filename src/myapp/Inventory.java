
package myapp;

import config.dbConnector;
import internalPages.InventoryPage;
import java.awt.Color;
import javax.swing.JOptionPane;


public class Inventory extends javax.swing.JFrame {

    public Object action;
    private Color navcolor;
    
    public Inventory() {
        initComponents();
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        close1 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        add = new javax.swing.JPanel();
        st_label = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        tag_type = new javax.swing.JTextField();
        product_id = new javax.swing.JTextField();
        price_field = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        stock_count1 = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel3.setBackground(new java.awt.Color(255, 255, 153));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel4.setBackground(new java.awt.Color(255, 255, 204));
        jPanel4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jPanel4.setLayout(null);

        jLabel2.setFont(new java.awt.Font("Century Gothic", 1, 24)); // NOI18N
        jLabel2.setText("INVENTORY");
        jPanel4.add(jLabel2);
        jLabel2.setBounds(20, 10, 300, 40);

        close1.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        close1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        close1.setText("X");
        close1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                close1MouseClicked(evt);
            }
        });
        jPanel4.add(close1);
        close1.setBounds(540, 10, 40, 40);

        jPanel3.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 590, 60));

        jLabel6.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel6.setText("Product ID:");
        jPanel3.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 80, 120, 30));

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
        st_label.setText("SAVE");
        st_label.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                st_labelMouseClicked(evt);
            }
        });
        add.add(st_label, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 20, 100, 20));

        jPanel3.add(add, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 270, 100, 50));

        jLabel7.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel7.setText("Egg Type:");
        jPanel3.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 120, 150, 30));

        tag_type.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        tag_type.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        tag_type.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        jPanel3.add(tag_type, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 120, 370, 30));

        product_id.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        product_id.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        product_id.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        product_id.setEnabled(false);
        jPanel3.add(product_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 80, 370, 30));

        price_field.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        price_field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        price_field.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        jPanel3.add(price_field, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 220, 370, 30));

        jLabel12.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel12.setText("PRICE:");
        jPanel3.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 210, 140, 30));

        stock_count1.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        stock_count1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        stock_count1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        jPanel3.add(stock_count1, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 170, 370, 30));

        jLabel13.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel13.setText("QUANTITY:");
        jPanel3.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 170, 140, 30));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/eggbackground.jpg"))); // NOI18N
        jLabel1.setText("jLabel1");
        jPanel3.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 570, 320));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 339, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void close1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_close1MouseClicked
        close();
    }//GEN-LAST:event_close1MouseClicked

    private void st_labelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_st_labelMouseClicked
addMouseClicked(evt); 

    }//GEN-LAST:event_st_labelMouseClicked

    private void addMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_addMouseClicked
                                    
                              
                          
                                   
   if("Add".equals(action)){
        if(tag_type.getText().isEmpty() || stock_count1.getText().isEmpty() || price_field.getText().isEmpty()){
            JOptionPane.showMessageDialog(null, "All fields are required!");
        } else {
            dbConnector dbc = new dbConnector();
            
            // Updated Query: Removed single quotes around numeric values (stock and price)
            String query = "INSERT INTO tbl_inventory (tag_type, stock_count, price) "
                         + "VALUES ('" + tag_type.getText() + "', " + stock_count1.getText() + ", " + price_field.getText() + ")";
            
            if(dbc.insertData(query) == 1){
                JOptionPane.showMessageDialog(null, "Product Added Successfully!");
                close(); 
            }
        }
    } else if("Update".equals(action)){
        dbConnector dbc = new dbConnector();
        
        // Updated Query: Removed single quotes around numeric values
        String query = "UPDATE tbl_inventory SET "
                     + "tag_type = '" + tag_type.getText() + "', "
                     + "stock_count = " + stock_count1.getText() + ", "
                     + "price = " + price_field.getText() + " "
                     + "WHERE product_id = " + product_id.getText();

        if (dbc.insertData(query) == 1) {
            JOptionPane.showMessageDialog(null, "Product Updated Successfully!");
            close(); 
        }
    }


    }//GEN-LAST:event_addMouseClicked

    private void addMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_addMouseEntered
        Color bodycolor = null;
        add.setBackground(bodycolor);
    }//GEN-LAST:event_addMouseEntered

    private void addMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_addMouseExited
        add.setBackground(navcolor);
    }//GEN-LAST:event_addMouseExited

   
    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Inventory().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel add;
    private javax.swing.JLabel close1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    public javax.swing.JTextField price_field;
    public javax.swing.JTextField product_id;
    public javax.swing.JLabel st_label;
    public javax.swing.JTextField stock_count1;
    public javax.swing.JTextField tag_type;
    // End of variables declaration//GEN-END:variables

    private void close() {
    
    this.dispose();

    
    dashBoard main = new dashBoard(); 
    main.setVisible(true);

    
    InventoryPage pg = new InventoryPage();
    pg.setVisible(true);


    }

   private int validateRegister() {
    if (tag_type.getText().isEmpty() || price_field.getText().isEmpty()) {
        return 0;
    }
    return 1;
}
}
