package com.upi.app.main;

import com.upi.app.model.Account;
import com.upi.app.model.Transaction;
import com.upi.app.model.User;
import com.upi.app.service.AuthService;
import com.upi.app.service.TransactionService;
import com.upi.app.service.UserService;
import com.upi.app.service.ValidationService;
import com.upi.app.storage.DataStore;

import java.time.LocalDate;
import java.util.Scanner;

public class UPIApp {

    private static DataStore dataStore = new DataStore();
    private static AuthService authService = new AuthService(dataStore);
    private static UserService userService = new UserService(dataStore);
    private static TransactionService transactionService = new TransactionService(dataStore);
    private static User loggedInUser = null;

    public static void main(String[] args) {
        seedInitialData();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            if (loggedInUser == null) {
                showLoginMenu(scanner);
            } else {
                showDashboardMenu(scanner);
            }
        }
    }

    private static void showLoginMenu(Scanner scanner) {
        System.out.println("\n--- Welcome to Easy Pay ---");
        System.out.print("Enter Mobile Number: ");
        String mobileNumber = scanner.nextLine();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        if (!ValidationService.isValidMobileNumber(mobileNumber)) {
            System.out.println("Invalid mobile number format. Please enter a 10-digit number.");
            return;
        }

        loggedInUser = authService.login(mobileNumber, password);

        if (loggedInUser != null) {
            System.out.println("\nLogin Successful! Welcome, " + loggedInUser.getUserName());
        } else {
            System.out.println("\nInvalid credentials. Please try again.");
        }
    }

    private static void showDashboardMenu(Scanner scanner) {
        System.out.println("\n--- Dashboard ---");
        System.out.println("1. Send Money");
        System.out.println("2. View Transactions");
        System.out.println("3. Check Balance");
        System.out.println("4. Logout");
        System.out.print("Choose an option: ");

        int choice = scanner.nextInt();
        scanner.nextLine(); 

        switch (choice) {
            case 1:
                handleSendMoney(scanner);
                break;
            case 2:
                handleViewTransactions();
                break;
            case 3:
                handleCheckBalance(scanner);
                break;
            case 4:
                System.out.println("Logging out. Goodbye!");
                loggedInUser = null;
                break;
            default:
                System.out.println("Invalid option. Please try again.");
        }
    }

    private static void handleSendMoney(Scanner scanner) {
        System.out.print("Enter recipient's mobile number: ");
        String mobileNumber = scanner.nextLine();

        if (!ValidationService.isValidMobileNumber(mobileNumber)) {
            System.out.println("Invalid recipient mobile number format.");
            return;
        }

        User recipient = userService.findUserByMobileNumber(mobileNumber);
        if (recipient == null) {
            System.out.println("Recipient not found.");
            return;
        }

        System.out.println("Recipient: " + recipient.getUserName());
        System.out.print("Enter amount to send: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Enter your PIN: ");
        String pin = scanner.nextLine();

        try {
            Transaction transaction = transactionService.sendMoney(loggedInUser, recipient, amount, pin);
            System.out.println("Transaction successful!");
            transaction.display();
        } catch (Exception e) {
            System.out.println("Transaction failed: " + e.getMessage());
        }
    }

    private static void handleViewTransactions() {
        System.out.println("\n--- Your Transactions ---");
        boolean found = false;
        for (Transaction t : dataStore.transactions) {
            if (t.getSenderId().equals(loggedInUser.getUserId()) || t.getRecipientId().equals(loggedInUser.getUserId())) {
                t.display();
                System.out.println("--------------------");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No transactions found.");
        }
    }

    private static void handleCheckBalance(Scanner scanner) {
        if (loggedInUser.getAccounts().isEmpty()) {
            System.out.println("No account linked.");
            return;
        }
        System.out.print("Enter your PIN to check balance: ");
        String pin = scanner.nextLine();
        Account account = loggedInUser.getAccounts().get(0); 
        if (account.getPin().equals(pin)) {
            account.showBalance();
        } else {
            System.out.println("Invalid PIN.");
        }
    }


    private static void seedInitialData() {

        User surya = new User("surya", "Surya", "surya@example.com", "9876543210", "pass123");
        User ravi = new User("ravi", "Ravi", "ravi@example.com", "8765432109", "pass456");

        Account suryaAccount = new Account("Surya", 5000.0, "1234");
        Account raviAccount = new Account("Ravi", 2000.0, "5678");

        surya.addAccount(suryaAccount);
        ravi.addAccount(raviAccount);
        System.out.println(LocalDate.now());
        dataStore.users.put(surya.getUserId(), surya);
        dataStore.users.put(ravi.getUserId(), ravi);
    }
}
