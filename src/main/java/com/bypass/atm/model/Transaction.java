package com.bypass.atm.model;

/**
 * Transaction Model Class
 * Represents a bank transaction
 */
public class Transaction {
    private int transactionId;
    private String accountNumber;
    private String transactionType; // WITHDRAWAL, DEPOSIT
    private double amount;
    private java.sql.Timestamp transactionDate;
    private String status; // SUCCESS, FAILED
    private String description;

    // Default constructor
    public Transaction() {
    }

    // Constructor with parameters
    public Transaction(int transactionId, String accountNumber, String transactionType,
                      double amount, java.sql.Timestamp transactionDate, String status, String description) {
        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.transactionType = transactionType;
        this.amount = amount;
        this.transactionDate = transactionDate;
        this.status = status;
        this.description = description;
    }

    // Getters and Setters
    public int getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public java.sql.Timestamp getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(java.sql.Timestamp transactionDate) {
        this.transactionDate = transactionDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "transactionId=" + transactionId +
                ", accountNumber='" + accountNumber + '\'' +
                ", transactionType='" + transactionType + '\'' +
                ", amount=" + amount +
                ", transactionDate=" + transactionDate +
                ", status='" + status + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}

