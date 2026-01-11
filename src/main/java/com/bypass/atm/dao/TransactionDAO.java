package com.bypass.atm.dao;

import com.bypass.atm.model.Transaction;
import com.bypass.atm.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Transaction operations
 */
public class TransactionDAO {
    
    /**
     * Create a new transaction record
     * @param accountNumber Account number
     * @param transactionType Transaction type (WITHDRAWAL, DEPOSIT)
     * @param amount Transaction amount
     * @param status Transaction status (SUCCESS, FAILED)
     * @param description Transaction description
     * @return Transaction ID if successful, -1 otherwise
     */
    public int createTransaction(String accountNumber, String transactionType, 
                                double amount, String status, String description) {
        String query = "INSERT INTO transactions (account_number, transaction_type, amount, transaction_date, status, description) " +
                      "VALUES (?, ?, ?, NOW(), ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, accountNumber);
            pstmt.setString(2, transactionType);
            pstmt.setDouble(3, amount);
            pstmt.setString(4, status);
            pstmt.setString(5, description);
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error creating transaction: " + e.getMessage());
            e.printStackTrace();
        }
        
        return -1;
    }

    /**
     * Get transaction history for an account
     * @param accountNumber Account number
     * @param limit Number of records to retrieve
     * @return List of transactions
     */
    public List<Transaction> getTransactionHistory(String accountNumber, int limit) {
        String query = "SELECT * FROM transactions WHERE account_number = ? " +
                      "ORDER BY transaction_date DESC LIMIT ?";
        List<Transaction> transactions = new ArrayList<>();
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, accountNumber);
            pstmt.setInt(2, limit);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Transaction transaction = new Transaction();
                transaction.setTransactionId(rs.getInt("transaction_id"));
                transaction.setAccountNumber(rs.getString("account_number"));
                transaction.setTransactionType(rs.getString("transaction_type"));
                transaction.setAmount(rs.getDouble("amount"));
                transaction.setTransactionDate(rs.getTimestamp("transaction_date"));
                transaction.setStatus(rs.getString("status"));
                transaction.setDescription(rs.getString("description"));
                transactions.add(transaction);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching transaction history: " + e.getMessage());
            e.printStackTrace();
        }
        
        return transactions;
    }

    /**
     * Get transaction by ID
     * @param transactionId Transaction ID
     * @return Transaction object or null if not found
     */
    public Transaction getTransactionById(int transactionId) {
        String query = "SELECT * FROM transactions WHERE transaction_id = ?";
        Transaction transaction = null;
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, transactionId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                transaction = new Transaction();
                transaction.setTransactionId(rs.getInt("transaction_id"));
                transaction.setAccountNumber(rs.getString("account_number"));
                transaction.setTransactionType(rs.getString("transaction_type"));
                transaction.setAmount(rs.getDouble("amount"));
                transaction.setTransactionDate(rs.getTimestamp("transaction_date"));
                transaction.setStatus(rs.getString("status"));
                transaction.setDescription(rs.getString("description"));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching transaction: " + e.getMessage());
            e.printStackTrace();
        }
        
        return transaction;
    }
}

