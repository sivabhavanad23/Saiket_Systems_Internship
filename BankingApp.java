import java.util.Scanner;

public class BankingApp {

    static Scanner scanner = new Scanner(System.in);
    static Bank bank = new Bank("SaiKet National Bank");

    public static void main(String[] args) {
        printBanner();
        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("  Enter choice: ");
            System.out.println();
            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    depositMenu();
                    break;
                case 3:
                    withdrawMenu();
                    break;
                case 4:
                    checkBalance();
                    break;
                case 5:
                    transferMenu();
                    break;
                case 6:
                    historyMenu();
                    break;
                case 7:
                    bank.listAllAccounts();
                    break;
                case 8:
                    interestMenu();
                    break;
                case 0:
                    System.out.println("\n  Goodbye! Thank you for banking with "
                            + bank.getBankName() + ".");
                    running = false;
                    break;
                default:
                    System.out.println("  [!] Invalid option. Try again.");
            }
        }
        scanner.close();
    }

    // -- Create Account -------------------------------------------
    static void createAccount() {
        System.out.println("  --- Create New Account ---");
        System.out.println("  1. Savings Account");
        System.out.println("  2. Current Account");
        int type = readInt("  Select type: ");
        scanner.nextLine(); // flush leftover newline after readInt

        System.out.print("  Holder name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("  [!] Name cannot be empty.");
            return;
        }

        double deposit = readDouble("  Initial deposit (Rs.): ");

        try {
            if (type == 1) {
                double rate = readDouble("  Annual interest rate (%): ");
                SavingsAccount acc = bank.createSavingsAccount(name, deposit, rate);
                System.out.println("\n  [+] Savings account created successfully!");
                acc.printAccountDetails();

            } else if (type == 2) {
                double limit = readDouble("  Overdraft limit (Rs.): ");
                CurrentAccount acc = bank.createCurrentAccount(name, deposit, limit);
                System.out.println("\n  [+] Current account created successfully!");
                acc.printAccountDetails();

            } else {
                System.out.println("  [!] Invalid account type selected.");
            }
        } catch (BankAccount.InvalidAmountException e) {
            System.out.println("  [!] Error: " + e.getMessage());
        }
    }

    // -- Deposit --------------------------------------------------
    static void depositMenu() {
        System.out.println("  --- Deposit ---");
        String accNo  = readAccNo();
        double amount = readDouble("  Amount (Rs.): ");
        try {
            BankAccount acc = bank.getAccount(accNo);
            acc.deposit(amount);
            System.out.printf("  [+] Deposited Rs.%.2f | New Balance: Rs.%.2f%n",
                    amount, acc.getBalance());
        } catch (Bank.AccountNotFoundException e) {
            System.out.println("  [!] " + e.getMessage());
        } catch (BankAccount.InvalidAmountException e) {
            System.out.println("  [!] " + e.getMessage());
        }
    }

    // -- Withdraw -------------------------------------------------
    static void withdrawMenu() {
        System.out.println("  --- Withdraw ---");
        String accNo  = readAccNo();
        double amount = readDouble("  Amount (Rs.): ");
        try {
            BankAccount acc = bank.getAccount(accNo);
            acc.withdraw(amount);
            System.out.printf("  [+] Withdrawn Rs.%.2f | New Balance: Rs.%.2f%n",
                    amount, acc.getBalance());
        } catch (Bank.AccountNotFoundException e) {
            System.out.println("  [!] " + e.getMessage());
        } catch (BankAccount.InvalidAmountException e) {
            System.out.println("  [!] " + e.getMessage());
        } catch (BankAccount.InsufficientFundsException e) {
            System.out.println("  [!] " + e.getMessage());
        }
    }

    // -- Check Balance --------------------------------------------
    static void checkBalance() {
        System.out.println("  --- Check Balance ---");
        String accNo = readAccNo();
        try {
            bank.getAccount(accNo).printAccountDetails();
        } catch (Bank.AccountNotFoundException e) {
            System.out.println("  [!] " + e.getMessage());
        }
    }

    // -- Transfer -------------------------------------------------
    static void transferMenu() {
        System.out.println("  --- Fund Transfer ---");
        System.out.print("  From account: ");
        String from = scanner.next().trim().toUpperCase();
        System.out.print("  To   account: ");
        String to = scanner.next().trim().toUpperCase();
        double amount = readDouble("  Amount (Rs.): ");
        try {
            bank.transfer(from, to, amount);
            System.out.printf("  [+] Rs.%.2f transferred from %s to %s.%n",
                    amount, from, to);
        } catch (Bank.AccountNotFoundException e) {
            System.out.println("  [!] " + e.getMessage());
        } catch (BankAccount.InvalidAmountException e) {
            System.out.println("  [!] " + e.getMessage());
        } catch (BankAccount.InsufficientFundsException e) {
            System.out.println("  [!] " + e.getMessage());
        }
    }

    // -- Transaction History --------------------------------------
    static void historyMenu() {
        System.out.println("  --- Transaction History ---");
        String accNo = readAccNo();
        try {
            bank.getAccount(accNo).printTransactionHistory();
        } catch (Bank.AccountNotFoundException e) {
            System.out.println("  [!] " + e.getMessage());
        }
    }

    // -- Apply Interest -------------------------------------------
    static void interestMenu() {
        System.out.println("  --- Apply Interest ---");
        String accNo = readAccNo();
        try {
            BankAccount acc = bank.getAccount(accNo);
            if (acc instanceof SavingsAccount) {
                ((SavingsAccount) acc).applyInterest();
            } else {
                System.out.println("  [!] Interest is only applicable to Savings accounts.");
            }
        } catch (Bank.AccountNotFoundException e) {
            System.out.println("  [!] " + e.getMessage());
        }
    }

    // -- Helpers --------------------------------------------------
    static String readAccNo() {
        System.out.print("  Account number (e.g. ACC1001): ");
        return scanner.next().trim().toUpperCase();
    }

    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.next().trim());
            } catch (NumberFormatException e) {
                System.out.println("  [!] Enter a valid integer.");
            }
        }
    }

    static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.next().trim());
            } catch (NumberFormatException e) {
                System.out.println("  [!] Enter a valid number.");
            }
        }
    }

    // -- UI -------------------------------------------------------
    static void printBanner() {
        System.out.println();
        System.out.println("  +====================================+");
        System.out.println("  |      SAIKET NATIONAL BANK          |");
        System.out.println("  |      Basic Banking System v1.0     |");
        System.out.println("  +====================================+");
    }

    static void printMainMenu() {
        System.out.println();
        System.out.println("  +----- MAIN MENU --------------------+");
        System.out.println("  |  1. Create New Account             |");
        System.out.println("  |  2. Deposit                        |");
        System.out.println("  |  3. Withdraw                       |");
        System.out.println("  |  4. Check Balance / Account Info   |");
        System.out.println("  |  5. Transfer Funds                 |");
        System.out.println("  |  6. Transaction History            |");
        System.out.println("  |  7. List All Accounts              |");
        System.out.println("  |  8. Apply Interest (Savings only)  |");
        System.out.println("  |  0. Exit                           |");
        System.out.println("  +------------------------------------+");
    }
}