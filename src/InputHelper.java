import java.util.Scanner;

/**
 * Reads user input safely. It keeps asking until the input is valid,
 * so the program never crashes on bad input like "abc" or "-5".
 */
public class InputHelper {

    // Reads a whole number between min and max (inclusive)
    public static int readInt(Scanner sc, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("  Invalid choice. Enter a number from " + min + " to " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("  Invalid input '" + line + "'. Please enter a whole number.");
            }
        }
    }

    // Reads a decimal number that is greater than 0
    public static double readPositive(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                double value = Double.parseDouble(line);
                if (value > 0 && value < 1_000_000) {
                    return value;
                }
                System.out.println("  Value must be greater than 0 and less than 1,000,000.");
            } catch (NumberFormatException e) {
                System.out.println("  Invalid input '" + line + "'. Please enter a number.");
            }
        }
    }
}
