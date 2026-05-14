package com.upi.app.service;

import com.upi.app.model.User;
import com.upi.app.storage.DataStore;

public class AuthService {
    private DataStore dataStore;

    public AuthService(DataStore dataStore) {
        this.dataStore = dataStore;
    }

    public User login(String mobileNumber, String password) {
        for (User user : dataStore.users.values()) {
            if (user.getMobileNumber().equals(mobileNumber) && user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }
}
