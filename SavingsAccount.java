public class SavingsAccount extends BankAccount {

    private double interestRate;
    private static final double MIN_BALANCE = 500.00;

    // Constructor
    public SavingsAccount(String accountNumber, String accountHolder,
                          double initialBalance, double interestRate)
            throws InvalidAmountException {
        super(accountNumber, accountHolder, initialBalance);
        if (interestRate < 0)
            throw new InvalidAmountException("Interest rate cannot be negative.");
        this.interestRate = interestRate;
    }

    // Override withdraw: enforce minimum balance
    @Override
    public void withdraw(double amount)
            throws InvalidAmountException, InsufficientFundsException {
        if (amount <= 0)
            throw new InvalidAmountException("Withdrawal amount must be greater than zero.");
        if ((balance - amount) < MIN_BALANCE)
            throw new InsufficientFundsException(
                "Minimum balance of Rs." + fmt(MIN_BALANCE) + " must be maintained. " +
                "Max withdrawable: Rs." + fmt(balance - MIN_BALANCE));
        balance -= amount;
        addTransaction("Withdrawn  : Rs." + fmt(amount) + " | Balance: Rs." + fmt(balance));
    }

    // Apply interest
    public void applyInterest() {
        double interest = balance * (interestRate / 100.0);
        balance += interest;
        addTransaction("Interest @ " + interestRate + "% : +Rs." + fmt(interest) +
                       " | Balance: Rs." + fmt(balance));
        System.out.println("  [+] Interest Rs." + fmt(interest) +
                           " applied at " + interestRate + "%. New Balance: Rs." + fmt(balance));
    }

    // Print account details
    @Override
    public void printAccountDetails() {
        super.printAccountDetails();
        System.out.printf("  |  Interest     : %-19s%%|%n", interestRate);
        System.out.printf("  |  Min Balance  : Rs. %-16s|%n", fmt(MIN_BALANCE));
        System.out.println("  +--------------------------------------+");
    }

    @Override
    public String getAccountType() { return "Savings"; }
}