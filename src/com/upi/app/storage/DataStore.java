package com.upi.app.storage;

import com.upi.app.model.Transaction;
import com.upi.app.model.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataStore {
    public final Map<String, User> users = new HashMap<>();
    public final List<Transaction> transactions = new ArrayList<>();
}
