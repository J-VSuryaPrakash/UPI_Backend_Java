package com.upi.app.service;

import com.upi.app.model.User;
import com.upi.app.storage.DataStore;

public class UserService {
    private DataStore dataStore;

    public UserService(DataStore dataStore) {
        this.dataStore = dataStore;
    }

    public User findUserByMobileNumber(String mobileNumber) {
        for (User user : dataStore.users.values()) {
            if (user.getMobileNumber().equals(mobileNumber)) {
                return user;
            }
        }
        return null;
    }
}
