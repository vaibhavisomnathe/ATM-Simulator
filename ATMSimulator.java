// ATMSimulator.java
// Main console-based ATM program.

import java.util.Scanner;

public class ATMSimulator {
    private static final String ACCOUNTS_FILE = "data/accounts.csv";
    private static final String TRANSACTIONS_FILE = "data/transactions.csv";

    private DataStore store;
    private Scanner scanner = new Scanner(System.in);

    public ATMSimulator() {
        store = new DataStore(ACCOUNTS_FILE, TRANSACTIONS_FILE);
    }

    public static void main(String[] args) {
        ATMSimulator atm = new ATMSimulator();
        atm.run();
    }

    private void run() {
        System.out.println("=== Welcome to ATM Simulator ===");
        while (true) {
            System.out.println("\n1) Login  2) Create Account  3) Exit");
            System.out.print("Choose option: ");
            String option = scanner.nextLine();
            switch (option) {
                case "1" -> login();
                case "2" -> createAccount();
                case "3" -> { System.out.println("Goodbye!"); return; }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private void createAccount() {
        System.out.print("Enter account number: ");
        String accNo = scanner.nextLine();
        if (store.accountExists(accNo)) {
            System.out.println("Account already exists.");
            return;
        }
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter 4-digit PIN: ");
        String pin = scanner.nextLine();
        System.out.print("Initial deposit: ");
        double balance = Double.parseDouble(scanner.nextLine());
        Account account = new Account(accNo, name, pin, balance);
        store.addAccount(account);
        store.logTransaction(new Transaction(accNo, Transaction.Type.DEPOSIT, balance, "Initial deposit"));
        System.out.println("Account created successfully.");
    }

    private void login() {
        System.out.print("Enter account number: ");
        String accNo = scanner.nextLine();
        Account account = store.getAccount(accNo);
        if (account == null) {
            System.out.println("Account not found.");
            return;
        }
        System.out.print("Enter PIN: ");
        String pin = scanner.nextLine();
        if (!account.checkPin(pin)) {
            System.out.println("Incorrect PIN.");
            return;
        }
        System.out.println("Login successful. Welcome " + account.getName());
        accountMenu(account);
    }

    private void accountMenu(Account account) {
        while (true) {
            System.out.println("\n1) Balance  2) Deposit  3) Withdraw  4) Logout");
            System.out.print("Choose: ");
            String choice = scanner.nextLine();
            switch (choice) {
                case "1" -> System.out.println("Balance: " + account.getBalance());
                case "2" -> deposit(account);
                case "3" -> withdraw(account);
                case "4" -> { store.saveAccounts(); return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void deposit(Account account) {
        System.out.print("Enter deposit amount: ");
        double amt = Double.parseDouble(scanner.nextLine());
        account.deposit(amt);
        store.logTransaction(new Transaction(account.getAccountNumber(), Transaction.Type.DEPOSIT, amt, "Deposit"));
        System.out.println("Deposit successful. New balance: " + account.getBalance());
    }

    private void withdraw(Account account) {
        System.out.print("Enter withdraw amount: ");
        double amt = Double.parseDouble(scanner.nextLine());
        if (!account.withdraw(amt)) {
            System.out.println("Insufficient balance.");
            return;
        }
        store.logTransaction(new Transaction(account.getAccountNumber(), Transaction.Type.WITHDRAWAL, amt, "Withdrawal"));
        System.out.println("Withdrawal successful. New balance: " + account.getBalance());
    }
}