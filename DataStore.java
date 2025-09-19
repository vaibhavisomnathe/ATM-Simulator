// DataStore.java
// Handles CSV file operations for accounts and transactions.

import java.io.*;
import java.util.*;

public class DataStore {
    private String accountsFile;
    private String transactionsFile;
    private Map<String, Account> accounts = new HashMap<>();

    public DataStore(String accountsFile, String transactionsFile) {
        this.accountsFile = accountsFile;
        this.transactionsFile = transactionsFile;
        loadAccounts();
    }

    private void loadAccounts() {
        try (BufferedReader br = new BufferedReader(new FileReader(accountsFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    String accNo = parts[0];
                    String name = parts[1];
                    String pin = parts[2];
                    double balance = Double.parseDouble(parts[3]);
                    accounts.put(accNo, new Account(accNo, name, pin, balance));
                }
            }
        } catch (IOException e) {
            System.out.println("Accounts file not found. Starting fresh.");
        }
    }

    public Account getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    public boolean accountExists(String accNo) {
        return accounts.containsKey(accNo);
    }

    public void addAccount(Account account) {
        accounts.put(account.getAccountNumber(), account);
        saveAccounts();
    }

    public void saveAccounts() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(accountsFile))) {
            for (Account a : accounts.values()) {
                bw.write(a.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving accounts: " + e.getMessage());
        }
    }

    public void logTransaction(Transaction t) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(transactionsFile, true))) {
            bw.write(t.toCsvLine());
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error writing transaction: " + e.getMessage());
        }
    }
}
