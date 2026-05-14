package com.upi.app.service;

import com.upi.app.model.Account;
import com.upi.app.model.Transaction;
import com.upi.app.utils.Storage;
public class Payment {

    public Transaction sendMoney(Account sender, Account receiver, Double amount) {

        try {
            if (amount <= 0) {
                throw new Exception("Invalid amount");
            }

            if (amount > sender.getBalance()) {
                throw new Exception("Insufficient balance");
            }

            sender.debit(amount);
            receiver.credit(amount);

            Transaction txn = new Transaction(Storage.transactionCount + 1, amount, "SUCCESS");
            Storage.addTransaction(txn);

            return txn;

        } catch (Exception e) {
            Transaction txn = new Transaction(Storage.transactionCount + 1, amount, "FAILED");
            Storage.addTransaction(txn);

            return txn;
        }
    }
}
