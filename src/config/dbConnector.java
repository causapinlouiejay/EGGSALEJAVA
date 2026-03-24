package config;

import java.sql.*;
import javax.swing.JOptionPane;

public class dbConnector {
    // Making this static ensures every 'new dbConnector()' uses the SAME connection
    public static Connection connect; 
            
    public dbConnector() {
        try {
            if (connect == null || connect.isClosed()) {
                String url = "jdbc:sqlite:jaysales.db"; 
                connect = DriverManager.getConnection(url);
            }
        } catch (SQLException ex) {
            System.out.println("Connection Error: " + ex.getMessage());
        }
    }
    // ... rest of your code

    
    public Connection connect_db(){
        try {
            connect = DriverManager.getConnection("jdbc:sqlite:jaysales.db");
        } catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Database Connection Failed!");
        }
        return connect;
    }
    
    // In dbConnector.java
public ResultSet getData(String sql) throws SQLException {
    checkConnection();
    // Using TYPE_SCROLL_INSENSITIVE allows you to manipulate the result 
    // without keeping a 'live' lock on the file
    Statement stmt = connect.createStatement(ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);
    return stmt.executeQuery(sql);
}
   public int insertData(String sql) {
    try {
        // Ensure connection is active
        if (connect == null || connect.isClosed()) {
            connect = DriverManager.getConnection("jdbc:sqlite:jaysales.db");
        }
        PreparedStatement pst = connect.prepareStatement(sql);
        pst.executeUpdate();
        pst.close();
        return 1;
    } catch (SQLException ex) {
        // This popup will tell you exactly why it's failing (e.g. "no such table")
        JOptionPane.showMessageDialog(null, "Connection Error: " + ex.getMessage());
        return 0;
    }
}

public void updateData(String sql) {
    try {
        if (connect == null || connect.isClosed()) {
            connect = DriverManager.getConnection("jdbc:sqlite:jaysales.db");
        }
        PreparedStatement pst = connect.prepareStatement(sql);
        int rowsUpdated = pst.executeUpdate();
        if (rowsUpdated > 0) {
            JOptionPane.showMessageDialog(null, "Data Updated Successfully!");
        } else {
            JOptionPane.showMessageDialog(null, "Update Failed: No record found with that ID.");
        }
        pst.close();
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, "Update Error: " + ex.getMessage());
    }
}
    public void deleteData(int id, String table, String table_id) {
        try {
            // SQLite requires PRAGMA foreign_keys = ON; to enforce deletions, 
            // but the standard DELETE syntax remains the same.
            String sql = "DELETE FROM " + table + " WHERE " + table_id + " = ?";
            PreparedStatement pst = connect.prepareStatement(sql);
            pst.setInt(1, id);
            int rowsDeleted = pst.executeUpdate();
            if(rowsDeleted > 0) {
                JOptionPane.showMessageDialog(null, "Deleted Successfully!");
            }
            pst.close();
        } catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
    }

   private void checkConnection() throws SQLException {
    if (connect == null || connect.isClosed()) {
        String url = "jdbc:sqlite:jaysales.db"; 
        connect = DriverManager.getConnection(url);
    }
}
   }