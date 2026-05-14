package com.upi.app.model;

public class Bank {
    Long bankId;
    String bankName;
    Boolean isOperational;

    public Bank(Long bankId, String bankName, Boolean isOperational) {
        this.bankId = bankId;
        this.bankName = bankName;
        this.isOperational = isOperational;
    }

    public void displayBank() {
        System.out.println("Bank: " + bankName + " | Active: " + isOperational);
    }
}
