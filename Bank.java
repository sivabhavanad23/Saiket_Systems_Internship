import java.util.HashMap;
import java.util.Map;

public class Bank {

    private String bankName;
    private Map<String, BankAccount> accounts;
    private int nextAccountNumber;

    // Custom Exception
    public static class AccountNotFoundException extends Exception {
        public AccountNotFoundException(String msg) { super(msg); }
    }

    // Constructor
    public Bank(String bankName) {
        this.bankName          = bankName;
        this.accounts          = new HashMap<String, BankAccount>();
        this.nextAccountNumber = 1001;
    }

    // Generate account number
    private String generateAccountNumber() {
        return "ACC" + (nextAccountNumber++);
    }

    // Create savings account
    public SavingsAccount createSavingsAccount(String holder,
            double initialDeposit, double interestRate)
            throws BankAccount.InvalidAmountException {
        String accNo = generateAccountNumber();
        SavingsAccount acc = new SavingsAccount(accNo, holder, initialDeposit, interestRate);
        accounts.put(accNo, acc);
        return acc;
    }

    // Create current account
    public CurrentAccount createCurrentAccount(String holder,
            double initialDeposit, double overdraftLimit)
            throws BankAccount.InvalidAmountException {
        String accNo = generateAccountNumber();
        CurrentAccount acc = new CurrentAccount(accNo, holder, initialDeposit, overdraftLimit);
        accounts.put(accNo, acc);
        return acc;
    }

    // Get account by number
    public BankAccount getAccount(String accountNumber) throws AccountNotFoundException {
        BankAccount acc = accounts.get(accountNumber);
        if (acc == null)
            throw new AccountNotFoundException("Account not found: " + accountNumber);
        return acc;
    }

    // Transfer funds between accounts
    public void transfer(String fromAccNo, String toAccNo, double amount)
            throws AccountNotFoundException,
                   BankAccount.InvalidAmountException,
                   BankAccount.InsufficientFundsException {
        BankAccount from = getAccount(fromAccNo);
        BankAccount to   = getAccount(toAccNo);
        from.withdraw(amount);
        to.deposit(amount);
        from.addTransaction("Transferred: Rs." + BankAccount.fmt(amount) +
                            " -> " + toAccNo +
                            " | Balance: Rs." + BankAccount.fmt(from.getBalance()));
        to.addTransaction("Received   : Rs." + BankAccount.fmt(amount) +
                          " <- " + fromAccNo +
                          " | Balance: Rs." + BankAccount.fmt(to.getBalance()));
    }

    // List all accounts
    public void listAllAccounts() {
        System.out.println("\n  === " + bankName + " - All Accounts ===");
        if (accounts.isEmpty()) {
            System.out.println("  No accounts registered yet.");
            return;
        }
        System.out.printf("  %-10s  %-20s  %-10s  %s%n",
                          "Acc No", "Holder", "Type", "Balance");
        System.out.println("  " + repeat('-', 58));
        for (BankAccount acc : accounts.values()) {
            System.out.printf("  %-10s  %-20s  %-10s  Rs. %s%n",
                acc.getAccountNumber(),
                acc.getAccountHolder(),
                acc.getAccountType(),
                BankAccount.fmt(acc.getBalance()));
        }
        System.out.println("  " + repeat('-', 58));
    }

    // Getters
    public String  getBankName()               { return bankName; }
    public boolean accountExists(String accNo) { return accounts.containsKey(accNo); }

    // Helper
    private static String repeat(char c, int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) sb.append(c);
        return sb.toString();
    }
}