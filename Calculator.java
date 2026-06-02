import java.util.InputMismatchException;
import java.util.Scanner;

public class Calculator {


    static double add(double a, double b) {
        return a + b;
    }

    static double subtract(double a, double b) {
        return a - b;
    }

    static double multiply(double a, double b) {
        return a * b;
    }

    static double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero.");
        }
        return a / b;
    }

    static double modulus(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot modulo by zero.");
        }
        return a % b;
    }

    // ── Display Helpers ─────────────────────────────────────────────────────

    static void printMenu() {
        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("║       Java Calculator        ║");
        System.out.println("╠══════════════════════════════╣");
        System.out.println("║  1. Addition       ( a + b ) ║");
        System.out.println("║  2. Subtraction    ( a - b ) ║");
        System.out.println("║  3. Multiplication ( a * b ) ║");
        System.out.println("║  4. Division       ( a ÷ b ) ║");
        System.out.println("║  5. Modulus        ( a % b ) ║");
        System.out.println("║  6. Exit                     ║");
        System.out.println("╚══════════════════════════════╝");
        System.out.print("Select operation (1-6): ");
    }

    static void printResult(double a, String op, double b, double result) {
        // Format: remove unnecessary decimal places for whole numbers
        String fmt = (result == Math.floor(result) && !Double.isInfinite(result))
                ? "%.0f" : "%.6g";
        System.out.printf("%nResult: %.6g %s %.6g = " + fmt + "%n", a, op, b, result);
    }



    /**
     * Reads a double from the user, looping until valid input is given.
     * Demonstrates: exception handling for bad input types.
     */
    static double readDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return sc.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("  ✗  Invalid input — please enter a number.");
                sc.nextLine(); // flush the bad token
            }
        }
    }


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("Welcome to the Java Calculator!");

        while (running) {
            printMenu();

            int choice;
            try {
                choice = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("  ✗  Please enter a number between 1 and 6.");
                scanner.nextLine();
                continue;
            }

            // Exit condition
            if (choice == 6) {
                System.out.println("\nGoodbye! Thanks for using Java Calculator.");
                running = false;
                break;
            }

            // Validate menu range
            if (choice < 1 || choice > 6) {
                System.out.println("  ✗  Invalid choice. Select 1–6.");
                continue;
            }

            // Read operands
            double a = readDouble(scanner, "Enter first number : ");
            double b = readDouble(scanner, "Enter second number: ");

            // Perform operation with exception handling
            try {
                switch (choice) {
                    case 1 -> printResult(a, "+", b, add(a, b));
                    case 2 -> printResult(a, "-", b, subtract(a, b));
                    case 3 -> printResult(a, "×", b, multiply(a, b));
                    case 4 -> printResult(a, "÷", b, divide(a, b));   // may throw
                    case 5 -> printResult(a, "%", b, modulus(a, b));  // may throw
                }
            } catch (ArithmeticException e) {
                // Edge-case handling: division / modulo by zero
                System.out.println("\n  ⚠  Error: " + e.getMessage());
            }
        }

        scanner.close();
    }
}
