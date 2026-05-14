package com.upi.app.model;

import java.util.ArrayList;
import java.util.List;

public class User {
    String userId;
    String userName;
    String userEmail;
    String mobileNumber;
    String password;
    private List<Account> accounts;

    public User(String userId, String userName, String userEmail, String mobileNumber, String password) {
        this.userId = userId;
        this.userName = userName;
        this.userEmail = userEmail;
        this.mobileNumber = mobileNumber;
        this.password = password;
        this.accounts = new ArrayList<>();
    }

    public String getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public String getPassword() {
        return password;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public void addAccount(Account account) {
        this.accounts.add(account);
    }

    public void displayUser() {
        System.out.println("User: " + userName + " Email: " + userEmail);
    }
}