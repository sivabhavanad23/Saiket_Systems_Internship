public class CurrentAccount extends BankAccount {

    private double overdraftLimit;

    // Constructor
    public CurrentAccount(String accountNumber, String accountHolder,
                          double initialBalance, double overdraftLimit)
            throws InvalidAmountException {
        super(accountNumber, accountHolder, initialBalance);
        if (overdraftLimit < 0)
            throw new InvalidAmountException("Overdraft limit cannot be negative.");
        this.overdraftLimit = overdraftLimit;
    }

    // Override withdraw: allow overdraft
    @Override
    public void withdraw(double amount)
            throws InvalidAmountException, InsufficientFundsException {
        if (amount <= 0)
            throw new InvalidAmountException("Withdrawal amount must be greater than zero.");
        if (amount > balance + overdraftLimit)
            throw new InsufficientFundsException(
                "Exceeds overdraft limit. Max withdrawable: Rs." +
                fmt(balance + overdraftLimit));
        balance -= amount;
        String note = (balance < 0) ? " [OVERDRAFT ACTIVE]" : "";
        addTransaction("Withdrawn  : Rs." + fmt(amount) +
                       " | Balance: Rs." + fmt(balance) + note);
    }

    // Print account details
    @Override
    public void printAccountDetails() {
        super.printAccountDetails();
        System.out.printf("  |  Overdraft    : Rs. %-16s|%n", fmt(overdraftLimit));
        System.out.println("  +--------------------------------------+");
    }

    @Override
    public String getAccountType() { return "Current"; }
}