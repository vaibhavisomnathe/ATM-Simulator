// Transaction.java
// Records ATM transactions.

import java.time.LocalDateTime;

public class Transaction {
    public enum Type { DEPOSIT, WITHDRAWAL, TRANSFER }

    private String accountNumber;
    private Type type;
    private double amount;
    private String details;
    private LocalDateTime timestamp;

    public Transaction(String accountNumber, Type type, double amount, String details) {
        this.accountNumber = accountNumber;
        this.type = type;
        this.amount = amount;
        this.details = details;
        this.timestamp = LocalDateTime.now();
    }

    public String toCsvLine() {
        return timestamp + "," + accountNumber + "," + type + "," + amount + "," + details;
    }
}