package com.bypass.atm.model;

/**
 * Permission Model Class
 * Represents a permission request for PIN-less withdrawal
 */
public class Permission {
    private int requestId;
    private String accountNumber;
    private String status; // PENDING, APPROVED, REJECTED, EXPIRED
    private java.sql.Timestamp requestDate;
    private java.sql.Timestamp expiryDate;
    private double requestedAmount;
    private String requesterDetails;

    // Default constructor
    public Permission() {
    }

    // Constructor with parameters
    public Permission(int requestId, String accountNumber, String status, 
                     java.sql.Timestamp requestDate, java.sql.Timestamp expiryDate,
                     double requestedAmount, String requesterDetails) {
        this.requestId = requestId;
        this.accountNumber = accountNumber;
        this.status = status;
        this.requestDate = requestDate;
        this.expiryDate = expiryDate;
        this.requestedAmount = requestedAmount;
        this.requesterDetails = requesterDetails;
    }

    // Getters and Setters
    public int getRequestId() {
        return requestId;
    }

    public void setRequestId(int requestId) {
        this.requestId = requestId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public java.sql.Timestamp getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(java.sql.Timestamp requestDate) {
        this.requestDate = requestDate;
    }

    public java.sql.Timestamp getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(java.sql.Timestamp expiryDate) {
        this.expiryDate = expiryDate;
    }

    public double getRequestedAmount() {
        return requestedAmount;
    }

    public void setRequestedAmount(double requestedAmount) {
        this.requestedAmount = requestedAmount;
    }

    public String getRequesterDetails() {
        return requesterDetails;
    }

    public void setRequesterDetails(String requesterDetails) {
        this.requesterDetails = requesterDetails;
    }

    @Override
    public String toString() {
        return "Permission{" +
                "requestId=" + requestId +
                ", accountNumber='" + accountNumber + '\'' +
                ", status='" + status + '\'' +
                ", requestDate=" + requestDate +
                ", expiryDate=" + expiryDate +
                ", requestedAmount=" + requestedAmount +
                ", requesterDetails='" + requesterDetails + '\'' +
                '}';
    }
}

