package com.bypass.atm.service;

import com.bypass.atm.dao.PermissionDAO;
import com.bypass.atm.dao.TransactionDAO;
import com.bypass.atm.dao.UserDAO;
import com.bypass.atm.model.Permission;
import com.bypass.atm.model.Transaction;
import com.bypass.atm.model.User;

import java.util.List;

/**
 * Service Layer for ATM Operations
 * Contains business logic for ATM transactions
 */
public class ATMService {
    private UserDAO userDAO;
    private PermissionDAO permissionDAO;
    private TransactionDAO transactionDAO;

    public ATMService() {
        this.userDAO = new UserDAO();
        this.permissionDAO = new PermissionDAO();
        this.transactionDAO = new TransactionDAO();
    }

    /**
     * Authenticate user by account number
     * @param accountNumber Account number
     * @return User object if account exists, null otherwise
     */
    public User authenticateUser(String accountNumber) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            return null;
        }
        
        return userDAO.getUserByAccountNumber(accountNumber.trim());
    }

    /**
     * Get account balance
     * @param accountNumber Account number
     * @return Balance amount, -1 if account not found
     */
    public double getBalance(String accountNumber) {
        User user = userDAO.getUserByAccountNumber(accountNumber);
        if (user != null) {
            return user.getBalance();
        }
        return -1;
    }

    /**
     * Check if account has active permission for withdrawal
     * @param accountNumber Account number
     * @return Permission object if active permission exists, null otherwise
     */
    public Permission checkPermission(String accountNumber) {
        return permissionDAO.getActivePermission(accountNumber);
    }

    /**
     * Process withdrawal with permission validation
     * @param accountNumber Account number
     * @param amount Withdrawal amount
     * @return Transaction result message
     */
    public String processWithdrawal(String accountNumber, double amount) {
        try {
            // Validate amount
            if (amount <= 0) {
                return "ERROR: Invalid withdrawal amount. Amount must be greater than zero.";
            }

            // Check if account exists
            User user = userDAO.getUserByAccountNumber(accountNumber);
            if (user == null) {
                return "ERROR: Account not found.";
            }

            // Check if account has sufficient balance
            if (user.getBalance() < amount) {
                transactionDAO.createTransaction(accountNumber, "WITHDRAWAL", amount, "FAILED", 
                    "Insufficient balance");
                return "ERROR: Insufficient balance. Available balance: $" + String.format("%.2f", user.getBalance());
            }

            // Check for active permission
            Permission permission = permissionDAO.getActivePermission(accountNumber);
            if (permission == null) {
                transactionDAO.createTransaction(accountNumber, "WITHDRAWAL", amount, "FAILED", 
                    "No active permission found");
                return "ERROR: No active permission found. Please request permission from account owner first.";
            }

            // Check if requested amount exceeds permission amount
            if (amount > permission.getRequestedAmount()) {
                transactionDAO.createTransaction(accountNumber, "WITHDRAWAL", amount, "FAILED", 
                    "Amount exceeds permitted limit");
                return "ERROR: Withdrawal amount exceeds permitted limit of $" + 
                       String.format("%.2f", permission.getRequestedAmount());
            }

            // Process withdrawal
            double newBalance = user.getBalance() - amount;
            boolean balanceUpdated = userDAO.updateBalance(accountNumber, newBalance);
            
            if (balanceUpdated) {
                // Record successful transaction
                transactionDAO.createTransaction(accountNumber, "WITHDRAWAL", amount, "SUCCESS", 
                    "PIN-less withdrawal with permission ID: " + permission.getRequestId());
                
                // Update permission status to used (optional - can be set to EXPIRED)
                permissionDAO.updatePermissionStatus(permission.getRequestId(), "EXPIRED");
                
                return "SUCCESS: Withdrawal of $" + String.format("%.2f", amount) + 
                       " processed successfully. New balance: $" + String.format("%.2f", newBalance);
            } else {
                transactionDAO.createTransaction(accountNumber, "WITHDRAWAL", amount, "FAILED", 
                    "Failed to update balance");
                return "ERROR: Failed to process withdrawal. Please try again.";
            }

        } catch (Exception e) {
            System.err.println("Error processing withdrawal: " + e.getMessage());
            e.printStackTrace();
            transactionDAO.createTransaction(accountNumber, "WITHDRAWAL", amount, "FAILED", 
                "System error: " + e.getMessage());
            return "ERROR: System error occurred. Please contact support.";
        }
    }

    /**
     * Get transaction history
     * @param accountNumber Account number
     * @param limit Number of records to retrieve
     * @return List of transactions
     */
    public List<Transaction> getTransactionHistory(String accountNumber, int limit) {
        return transactionDAO.getTransactionHistory(accountNumber, limit);
    }

    /**
     * Request permission for withdrawal (for web interface)
     * @param accountNumber Account number
     * @param requestedAmount Requested amount
     * @param requesterDetails Requester details
     * @return Request ID if successful, -1 otherwise
     */
    public int requestPermission(String accountNumber, double requestedAmount, String requesterDetails) {
        // Validate account exists
        if (!userDAO.accountExists(accountNumber)) {
            return -1;
        }
        
        return permissionDAO.createPermissionRequest(accountNumber, requestedAmount, requesterDetails);
    }

    /**
     * Approve permission request (for web interface)
     * @param requestId Request ID
     * @return true if approval successful
     */
    public boolean approvePermission(int requestId) {
        return permissionDAO.updatePermissionStatus(requestId, "APPROVED");
    }

    /**
     * Reject permission request (for web interface)
     * @param requestId Request ID
     * @return true if rejection successful
     */
    public boolean rejectPermission(int requestId) {
        return permissionDAO.updatePermissionStatus(requestId, "REJECTED");
    }
}

