package com.upi.app.model;

public class Transaction {
    private String transactionId;
    private String senderId;
    private String recipientId;
    private double amount;
    private String timestamp;
    private String status;

    public Transaction(String transactionId, String senderId, String recipientId, double amount, String timestamp, String status) {
        this.transactionId = transactionId;
        this.senderId = senderId;
        this.recipientId = recipientId;
        this.amount = amount;
        this.timestamp = timestamp;
        this.status = status;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getSenderId() {
        return senderId;
    }

    public String getRecipientId() {
        return recipientId;
    }

    public double getAmount() {
        return amount;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public String getStatus() {
        return status;
    }

    public void display() {
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Sender: " + senderId);
        System.out.println("Recipient: " + recipientId);
        System.out.println("Amount: " + amount);
        System.out.println("Date: " + timestamp);
        System.out.println("Status: " + status);
    }
}