package com.bypass.atm.dao;

import com.bypass.atm.model.Permission;
import com.bypass.atm.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Data Access Object for Permission operations
 */
public class PermissionDAO {
    
    /**
     * Get active permission for account
     * @param accountNumber Account number
     * @return Permission object if active permission exists, null otherwise
     */
    public Permission getActivePermission(String accountNumber) {
        String query = "SELECT * FROM permissions WHERE account_number = ? " +
                      "AND status = 'APPROVED' AND expiry_date > NOW() ORDER BY request_id DESC LIMIT 1";
        Permission permission = null;
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, accountNumber);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                permission = new Permission();
                permission.setRequestId(rs.getInt("request_id"));
                permission.setAccountNumber(rs.getString("account_number"));
                permission.setStatus(rs.getString("status"));
                permission.setRequestDate(rs.getTimestamp("request_date"));
                permission.setExpiryDate(rs.getTimestamp("expiry_date"));
                permission.setRequestedAmount(rs.getDouble("requested_amount"));
                permission.setRequesterDetails(rs.getString("requester_details"));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching permission: " + e.getMessage());
            e.printStackTrace();
        }
        
        return permission;
    }

    /**
     * Create a new permission request
     * @param accountNumber Account number
     * @param requestedAmount Requested amount
     * @param requesterDetails Requester details
     * @return Request ID if successful, -1 otherwise
     */
    public int createPermissionRequest(String accountNumber, double requestedAmount, String requesterDetails) {
        String query = "INSERT INTO permissions (account_number, status, request_date, expiry_date, requested_amount, requester_details) " +
                      "VALUES (?, 'PENDING', NOW(), DATE_ADD(NOW(), INTERVAL 1 HOUR), ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, accountNumber);
            pstmt.setDouble(2, requestedAmount);
            pstmt.setString(3, requesterDetails);
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error creating permission request: " + e.getMessage());
            e.printStackTrace();
        }
        
        return -1;
    }

    /**
     * Update permission status
     * @param requestId Request ID
     * @param status New status (APPROVED, REJECTED, EXPIRED)
     * @return true if update successful
     */
    public boolean updatePermissionStatus(int requestId, String status) {
        String query = "UPDATE permissions SET status = ? WHERE request_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, status);
            pstmt.setInt(2, requestId);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error updating permission status: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Check if account has active permission
     * @param accountNumber Account number
     * @return true if active permission exists
     */
    public boolean hasActivePermission(String accountNumber) {
        Permission permission = getActivePermission(accountNumber);
        return permission != null;
    }
}

