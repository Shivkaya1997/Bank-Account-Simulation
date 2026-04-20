import java.util.ArrayList;
import java.util.List;

class Account {
    private final String accountNumber;
    private final String accountHolder;
    private double balance;
    private final List<String> transactionHistory;

    public Account(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
        addTransaction("Account opened with initial balance: $" + initialBalance);
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            addTransaction("Deposited: $" + amount);
            System.out.println("Successfully deposited $" + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            addTransaction("Withdrew: $" + amount);
            System.out.println("Successfully withdrew $" + amount);
        } else {
            System.out.println("Insufficient funds or invalid amount.");
        }
    }

    private void addTransaction(String message) {
        transactionHistory.add(message);
    }

    public void displayStatement() {
        System.out.println("\n--- Transaction History for " + accountHolder + " (" + accountNumber + ") ---");
        for (String record : transactionHistory) {
            System.out.println(record);
        }
        System.out.println("Current Balance: $" + balance);
    }
}

public class BankApp {
    public static void main(String[] args) {
        // Initialize account
        Account myAccount = new Account("123456789", "Java Developer", 1000.0);

        // Perform operations
        myAccount.deposit(500.0);
        myAccount.withdraw(200.0);
        myAccount.withdraw(1500.0); // Testing insufficient funds

        // Output transaction history
        myAccount.displayStatement();
    }
}
