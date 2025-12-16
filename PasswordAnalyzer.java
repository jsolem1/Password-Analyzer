import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;

public class PasswordAnalyzer {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        ArrayList<String> passwordHistory = new ArrayList<String>();

        System.out.println("Welcome to the Password Analyzer!");

        boolean checkAnother;
        do {
            // Get password input
            System.out.print("Enter a password to check: ");
            String password = scanner.nextLine().trim();

            // Store password in history
            passwordHistory.add(password);

            // Initialize score
            int score = 0;

            // Check length
            if (password.length() >= 8) {
                score++;
            }

            // Check characters
            boolean hasUpper = false;
            boolean hasLower = false;
            boolean hasDigit = false;
            boolean hasSpecial = false;

            for (int i = 0; i < password.length(); i++) {
                char c = password.charAt(i);
                if (c >= 'A' && c <= 'Z') hasUpper = true;
                if (c >= 'a' && c <= 'z') hasLower = true;
                if (c >= '0' && c <= '9') hasDigit = true;
                if (!((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') || (c >= '0' && c <= '9'))) {
                    hasSpecial = true;
                }
            }

            if (hasUpper) score++;
            if (hasLower) score++;
            if (hasDigit) score++;
            if (hasSpecial) score++;

            // Print strength using complex if/else
            if (score == 5) {
                System.out.println("Strength: Strong");
            } else if (score >= 3) {
                System.out.println("Strength: Moderate");
            } else {
                System.out.println("Strength: Weak");
            }

            // Print score using switch statement
            switch(score) {
                case 5:
                    System.out.println("Score: 5/5");
                    break;
                case 4:
                case 3:
                    System.out.println("Score: " + score + "/5");
                    break;
                default:
                    System.out.println("Score: " + score + "/5");
            }

            // Print suggestions
            System.out.println("Suggestions:");
            if (password.length() < 8) System.out.println("- Make it at least 8 characters long");
            if (!hasUpper) System.out.println("- Add uppercase letters");
            if (!hasLower) System.out.println("- Add lowercase letters");
            if (!hasDigit) System.out.println("- Add numbers");
            if (!hasSpecial) System.out.println("- Add special characters like ! @ # $");
            if (score == 5) System.out.println("Nice! Your password meets all requirements.");

            // Random number example (required)
            int randNum = random.nextInt(100);
            System.out.println("Random number (example requirement): " + randNum);

            // Ask to check another password
            while (true) {
                System.out.print("Check another password? (y/n): ");
                String input = scanner.nextLine().trim().toLowerCase();
                if (input.equals("y")) {
                    checkAnother = true;
                    break;
                } else if (input.equals("n")) {
                    checkAnother = false;
                    break;
                } else {
                    System.out.println("Please type 'y' or 'n'.");
                }
            }

        } while (checkAnother);

        System.out.println("Goodbye!");
        scanner.close();
    }
}
