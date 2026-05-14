package com.upi.app.model;

public class Account {
    String accountHolderName;
    Double balance;
    String pin;

    public Account(String accountHolderName, Double balance, String pin) {
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.pin = pin;
    }

    public void showBalance() {
        System.out.println(accountHolderName + " Balance: " + balance);
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public String getPin() {
        return pin;
    }

    public void debit(Double amount) {
        balance -= amount;
    }

    public void credit(Double amount) {
        balance += amount;
    }
}