import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class BankAccount {

    protected String accountNumber;
    protected String accountHolder;
    protected double balance;
    protected List<String> transactionHistory;

    private static final DateTimeFormatter FORMATTER =
        DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    // Custom Exceptions
    public static class InsufficientFundsException extends Exception {
        public InsufficientFundsException(String message) { super(message); }
    }

    public static class InvalidAmountException extends Exception {
        public InvalidAmountException(String message) { super(message); }
    }

    // Constructor
    public BankAccount(String accountNumber, String accountHolder, double initialBalance)
            throws InvalidAmountException {
        if (initialBalance < 0)
            throw new InvalidAmountException("Initial balance cannot be negative.");
        this.accountNumber      = accountNumber;
        this.accountHolder      = accountHolder;
        this.balance            = initialBalance;
        this.transactionHistory = new ArrayList<String>();
        addTransaction("Account opened | Initial Balance: Rs." + fmt(initialBalance));
    }

    // Deposit
    public void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0)
            throw new InvalidAmountException("Deposit amount must be greater than zero.");
        balance += amount;
        addTransaction("Deposited  : Rs." + fmt(amount) + " | Balance: Rs." + fmt(balance));
    }

    // Withdraw
    public void withdraw(double amount)
            throws InvalidAmountException, InsufficientFundsException {
        if (amount <= 0)
            throw new InvalidAmountException("Withdrawal amount must be greater than zero.");
        if (amount > balance)
            throw new InsufficientFundsException(
                "Insufficient funds. Available: Rs." + fmt(balance));
        balance -= amount;
        addTransaction("Withdrawn  : Rs." + fmt(amount) + " | Balance: Rs." + fmt(balance));
    }

    // Log transaction (public so Bank.java can call it for transfers)
    public void addTransaction(String detail) {
        String ts = LocalDateTime.now().format(FORMATTER);
        transactionHistory.add("[" + ts + "] " + detail);
    }

    // Print transaction history
    public void printTransactionHistory() {
        System.out.println("\n  Transaction History  >>  Account: " + accountNumber);
        System.out.println("  " + line(65));
        if (transactionHistory.isEmpty()) {
            System.out.println("  No transactions recorded.");
        } else {
            for (String entry : transactionHistory)
                System.out.println("  " + entry);
        }
        System.out.println("  " + line(65));
    }

    // Print account details
    public void printAccountDetails() {
        System.out.println("\n  +--------------------------------------+");
        System.out.println("  |          ACCOUNT DETAILS             |");
        System.out.println("  +--------------------------------------+");
        System.out.printf( "  |  Account No   : %-20s|%n", accountNumber);
        System.out.printf( "  |  Holder       : %-20s|%n", accountHolder);
        System.out.printf( "  |  Type         : %-20s|%n", getAccountType());
        System.out.printf( "  |  Balance      : Rs. %-16s|%n", fmt(balance));
        System.out.println("  +--------------------------------------+");
    }

    // Getters
    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolder() { return accountHolder; }
    public double getBalance()        { return balance; }
    public String getAccountType()    { return "Basic"; }

    // Helpers
    protected static String fmt(double v)  { return String.format("%.2f", v); }
    private static String line(int n)      { 
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) sb.append('-');
        return sb.toString();
    }
}