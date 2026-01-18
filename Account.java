import java.util.*;

public class Account {
    private int accountNumber;
    private String name;
    private int pin;
    private double balance;
    private boolean isActive;
    private ArrayList<Transaction> transactions;

    public Account(int accountNumber, String name, int pin, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.pin = pin;
        this.balance = balance;
        this.isActive = true;
        this.transactions = new ArrayList<>();
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public int getPin() {
        return pin;
    }

    public double getBalance() {
        return balance;
    }

    public boolean isActive() {
        return isActive;
    }

    public void addTransaction(String type, double amount) {
        transactions.add(new Transaction(type, amount, balance));
    }

    public void deposit(double amount) {
        balance += amount;
        addTransaction("DEPOSIT", amount);
    }

    public boolean withdraw(double amount) {
        if (amount > balance || balance - amount < 1000) {
            return false;
        }
        balance -= amount;
        addTransaction("WITHDRAW", amount);
        return true;
    }

    public void showTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }
        for (Transaction t : transactions) {
            t.display();
        }
    }

    public void displayAccount() {
        System.out.println(
            "Account No: " + accountNumber +
            ", Name: " + name +
            ", Balance: " + balance +
            ", Status: " + (isActive ? "Active" : "Blocked")
        );
    }
}
