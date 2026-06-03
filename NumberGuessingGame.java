import java.util.Random;
import java.util.Scanner;


public class NumberGuessingGame {

    static final int MIN_NUMBER  = 1;
    static final int MAX_NUMBER  = 100;
    static final int MAX_ATTEMPTS = 10;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean playAgain = true;
        int bestScore = Integer.MAX_VALUE;   // tracks fewest attempts across sessions

        System.out.println("==============================================");
        System.out.println("        WELCOME TO THE NUMBER GUESSING GAME  ");
        System.out.println("==============================================");

        while (playAgain) {
            int result = playSingleGame(scanner);

            if (result > 0 && result < bestScore) {
                bestScore = result;
            }

            System.out.println("\n----------------------------------------------");
            System.out.print("Best score so far: ");
            System.out.println(bestScore == Integer.MAX_VALUE ? "N/A" : bestScore + " attempt(s)");
            System.out.println("----------------------------------------------");

            System.out.print("\nPlay again? (yes / no): ");
            String answer = scanner.nextLine().trim().toLowerCase();
            playAgain = answer.equals("yes") || answer.equals("y");
        }

        System.out.println("\nThanks for playing! Goodbye :)");
        scanner.close();
    }

    // 
    /**
     * Runs one complete round of the guessing game.
     *
     * @param scanner shared Scanner for reading user input
     * @return number of attempts if the player guessed correctly, -1 if they ran out
     */
    static int playSingleGame(Scanner scanner) {

        // --- Generate a random secret number ---
        Random random = new Random();
        int secretNumber = random.nextInt(MAX_NUMBER - MIN_NUMBER + 1) + MIN_NUMBER;

        int attempts   = 0;
        int lowerBound = MIN_NUMBER;
        int upperBound = MAX_NUMBER;
        boolean won    = false;

        System.out.println("\nI have picked a number between " + MIN_NUMBER
                + " and " + MAX_NUMBER + ".");
        System.out.println("You have " + MAX_ATTEMPTS + " attempts. Good luck!\n");

        // --- Loop: repeat until player guesses correctly or runs out of attempts ---
        while (attempts < MAX_ATTEMPTS) {

            int remaining = MAX_ATTEMPTS - attempts;
            System.out.println("[ Hint range: " + lowerBound + " – " + upperBound
                    + " ]  Attempts remaining: " + remaining);
            System.out.print("Enter your guess: ");

            // --- Read and validate input ---
            int guess = readValidInteger(scanner, lowerBound, upperBound);
            attempts++;

            // --- Conditional statements: compare guess to secret ---
            if (guess == secretNumber) {
                won = true;
                System.out.println("\n*** Correct! The number was " + secretNumber
                        + ". You guessed it in " + attempts + " attempt(s)! ***");
                break;

            } else if (guess > secretNumber) {
                System.out.println("Too HIGH! Try a lower number.\n");
                upperBound = guess - 1;   // narrow the search space downward

            } else {
                System.out.println("Too LOW! Try a higher number.\n");
                lowerBound = guess + 1;   // narrow the search space upward
            }
        }

        if (!won) {
            System.out.println("\nOut of attempts! The secret number was " + secretNumber + ".");
            return -1;
        }

        return attempts;
    }

    /**
     *
     * @param scanner shared Scanner
     * @param min     inclusive lower bound
     * @param max     inclusive upper bound
     * @return a validated integer in [min, max]
     */
    static int readValidInteger(Scanner scanner, int min, int max) {
        while (true) {
            try {
                String line  = scanner.nextLine().trim();
                int    value = Integer.parseInt(line);

                if (value < min || value > max) {
                    System.out.println("  Please enter a number between " + min
                            + " and " + max + ".");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("  Invalid input. Please enter a whole number.");
            }
            System.out.print("Enter your guess: ");
        }
    }
}