import java.util.Scanner;

/**
 * Task 2: Temperature Converter
 * Converts between Celsius, Fahrenheit, and Kelvin.
 * Skills: Core Java Concepts (Methods, User Input), Mathematical Operations
 */
public class TemperatureConverter {

    // ── Conversion Methods ──────────────────────────────────────────────────

    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32;
    }

    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5.0 / 9.0;
    }

    public static double celsiusToKelvin(double celsius) {
        return celsius + 273.15;
    }

    public static double kelvinToCelsius(double kelvin) {
        return kelvin - 273.15;
    }

    public static double fahrenheitToKelvin(double fahrenheit) {
        return celsiusToKelvin(fahrenheitToCelsius(fahrenheit));
    }

    public static double kelvinToFahrenheit(double kelvin) {
        return celsiusToFahrenheit(kelvinToCelsius(kelvin));
    }

    // ── Display Helpers ─────────────────────────────────────────────────────

    static void printMenu(String label, String[] options) {
        System.out.println("\n" + label);
        for (int i = 0; i < options.length; i++) {
            System.out.println("  " + (i + 1) + ". " + options[i]);
        }
        System.out.print("Enter choice (1-" + options.length + "): ");
    }

    static String unitSymbol(int choice) {
        switch (choice) {
            case 1: return "C";
            case 2: return "F";
            case 3: return "K";
            default: return "?";
        }
    }

    static String scaleName(int choice) {
        switch (choice) {
            case 1: return "Celsius";
            case 2: return "Fahrenheit";
            case 3: return "Kelvin";
            default: return "Unknown";
        }
    }

    // ── Conversion Dispatcher ───────────────────────────────────────────────

    static double performConversion(double value, int from, int to) {
        if (from == to) return value;

        // Normalise everything to Celsius first, then convert out
        double celsius;
        switch (from) {
            case 1: celsius = value; break;
            case 2: celsius = fahrenheitToCelsius(value); break;
            case 3: celsius = kelvinToCelsius(value); break;
            default: throw new IllegalArgumentException("Invalid scale: " + from);
        }

        switch (to) {
            case 1: return celsius;
            case 2: return celsiusToFahrenheit(celsius);
            case 3: return celsiusToKelvin(celsius);
            default: throw new IllegalArgumentException("Invalid scale: " + to);
        }
    }

    // ── Main ────────────────────────────────────────────────────────────────

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] scaleOptions = {"Celsius (C)", "Fahrenheit (F)", "Kelvin (K)"};

        System.out.println("+------------------------------+");
        System.out.println("|    Temperature Converter     |");
        System.out.println("+------------------------------+");

        boolean continueConverting = true;

        while (continueConverting) {

            // Choose input scale
            printMenu("Select INPUT scale:", scaleOptions);
            int fromChoice = -1;
            while (fromChoice < 1 || fromChoice > 3) {
                try {
                    fromChoice = Integer.parseInt(scanner.nextLine().trim());
                    if (fromChoice < 1 || fromChoice > 3)
                        System.out.print("Please enter 1, 2, or 3: ");
                } catch (NumberFormatException e) {
                    System.out.print("Invalid input. Enter 1, 2, or 3: ");
                }
            }

            // Choose output scale
            printMenu("Select OUTPUT scale:", scaleOptions);
            int toChoice = -1;
            while (toChoice < 1 || toChoice > 3) {
                try {
                    toChoice = Integer.parseInt(scanner.nextLine().trim());
                    if (toChoice < 1 || toChoice > 3)
                        System.out.print("Please enter 1, 2, or 3: ");
                } catch (NumberFormatException e) {
                    System.out.print("Invalid input. Enter 1, 2, or 3: ");
                }
            }

            // Enter temperature value
            System.out.printf("%nEnter temperature in %s (%s): ",
                    scaleName(fromChoice), unitSymbol(fromChoice));
            double inputValue = Double.NaN;
            while (Double.isNaN(inputValue)) {
                try {
                    inputValue = Double.parseDouble(scanner.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.print("Invalid number. Try again: ");
                }
            }

            // Validate Kelvin (cannot be below absolute zero)
            if (fromChoice == 3 && inputValue < 0) {
                System.out.println("\n  WARNING: Kelvin cannot be negative (absolute zero = 0 K).");
            } else {
                double result = performConversion(inputValue, fromChoice, toChoice);

                System.out.println("\n------------------------------");
                System.out.printf("  %.2f %s  ->  %.2f %s%n",
                        inputValue, unitSymbol(fromChoice),
                        result,     unitSymbol(toChoice));
                System.out.printf("  (%s to %s)%n",
                        scaleName(fromChoice), scaleName(toChoice));
                System.out.println("------------------------------");
            }

            System.out.print("\nConvert another temperature? (y/n): ");
            String again = scanner.nextLine().trim().toLowerCase();
            continueConverting = again.equals("y") || again.equals("yes");
        }

        System.out.println("\nGoodbye!");
        scanner.close();
    }
}