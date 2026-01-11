package com.bypass.atm.dao;

import com.bypass.atm.model.User;
import com.bypass.atm.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Data Access Object for User operations
 */
public class UserDAO {
    
    /**
     * Get user by account number
     * @param accountNumber Account number
     * @return User object or null if not found
     */
    public User getUserByAccountNumber(String accountNumber) {
        String query = "SELECT * FROM users WHERE account_number = ?";
        User user = null;
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, accountNumber);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                user = new User();
                user.setAccountNumber(rs.getString("account_number"));
                user.setName(rs.getString("name"));
                user.setBalance(rs.getDouble("balance"));
                user.setEmail(rs.getString("email"));
                user.setPhone(rs.getString("phone"));
                user.setAddress(rs.getString("address"));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching user: " + e.getMessage());
            e.printStackTrace();
        }
        
        return user;
    }

    /**
     * Update user balance
     * @param accountNumber Account number
     * @param newBalance New balance amount
     * @return true if update successful
     */
    public boolean updateBalance(String accountNumber, double newBalance) {
        String query = "UPDATE users SET balance = ? WHERE account_number = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setDouble(1, newBalance);
            pstmt.setString(2, accountNumber);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error updating balance: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Verify account exists
     * @param accountNumber Account number
     * @return true if account exists
     */
    public boolean accountExists(String accountNumber) {
        String query = "SELECT COUNT(*) FROM users WHERE account_number = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, accountNumber);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("Error checking account: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }
}

