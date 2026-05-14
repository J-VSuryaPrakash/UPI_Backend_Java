package com.upi.app.service;

import com.upi.app.model.Account;
import com.upi.app.model.Transaction;
import com.upi.app.model.User;
import com.upi.app.storage.DataStore;

import java.time.LocalDateTime;

public class TransactionService {
    private DataStore dataStore;

    public TransactionService(DataStore dataStore) {
        this.dataStore = dataStore;
    }

    public Transaction sendMoney(User sender, User recipient, double amount, String pin) throws Exception {
        
        if (sender.getAccounts().isEmpty()) {
            throw new Exception("Sender has no account linked.");
        }
        Account senderAccount = sender.getAccounts().get(0);

        // 1. Validate PIN
        if (!senderAccount.getPin().equals(pin)) {
            throw new Exception("Invalid PIN.");
        }

        // 2. Check for sufficient balance
        if (senderAccount.getBalance() < amount) {
            throw new Exception("Insufficient balance.");
        }

        if (recipient.getAccounts().isEmpty()) {
            throw new Exception("Recipient has no account linked.");
        }
        Account recipientAccount = recipient.getAccounts().get(0);

        // 3. Perform the transaction
        senderAccount.setBalance(senderAccount.getBalance() - amount);
        recipientAccount.setBalance(recipientAccount.getBalance() + amount);

        // 4. Record the transaction
        Transaction transaction = new Transaction(
                "TXN" + System.currentTimeMillis(),
                sender.getUserId(),
                recipient.getUserId(),
                amount,
                LocalDateTime.now().toString().split("T")[0] + " " + LocalDateTime.now().toString().split("T")[1].split("\\.")[0],
                "SUCCESS"
        );
        dataStore.transactions.add(transaction);

        return transaction;
    }
}
