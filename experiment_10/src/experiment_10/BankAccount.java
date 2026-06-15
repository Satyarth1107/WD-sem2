package experiment_10;
abstract class BankAccount {

    // Encapsulation - private data members
    private String accountNumber;
    private String accountHolderName;
    protected double balance;

    // Constructor
    public BankAccount(String accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    // Getters and Setters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public void setAccountHolderName(String name) {
        this.accountHolderName = name;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: Rs." + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Display account details
    public void displayDetails() {
        System.out.println("Account Number     : " + accountNumber);
        System.out.println("Account Holder     : " + accountHolderName);
        System.out.println("Balance            : Rs." + balance);
    }

    // Abstract method - Abstraction
    public abstract double calculateInterest();
}


// Inheritance - SavingsAccount extends BankAccount
class SavingsAccount extends BankAccount {

    private double interestRate = 4.0; // 4% per annum

    public SavingsAccount(String accountNumber, String accountHolderName, double balance) {
        super(accountNumber, accountHolderName, balance);
    }

    // Implementing abstract method
    @Override
    public double calculateInterest() {
        return (balance * interestRate) / 100;
    }

    @Override
    public void displayDetails() {
        System.out.println("\n--- Savings Account Details ---");
        super.displayDetails();
        System.out.println("Interest Rate      : " + interestRate + "%");
        System.out.println("Interest Earned    : Rs." + calculateInterest());
    }
}


// Inheritance - CurrentAccount extends BankAccount
class CurrentAccount extends BankAccount {

    private double interestRate = 2.0; // 2% per annum

    public CurrentAccount(String accountNumber, String accountHolderName, double balance) {
        super(accountNumber, accountHolderName, balance);
    }

    // Implementing abstract method
    @Override
    public double calculateInterest() {
        return (balance * interestRate) / 100;
    }

    @Override
    public void displayDetails() {
        System.out.println("\n--- Current Account Details ---");
        super.displayDetails();
        System.out.println("Interest Rate      : " + interestRate + "%");
        System.out.println("Interest Earned    : Rs." + calculateInterest());
    }
}


// Main class
class Exp10 {

    public static void main(String[] args) {

        // Create SavingsAccount object
        SavingsAccount savings = new SavingsAccount("SA101", "Krishna", 10000);
        savings.deposit(5000);
        savings.displayDetails();

        // Create CurrentAccount object
        CurrentAccount current = new CurrentAccount("CA202", "Rahul Sharma", 20000);
        current.deposit(3000);
        current.displayDetails();
    }
}