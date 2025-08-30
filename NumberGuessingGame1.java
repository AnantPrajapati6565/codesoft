
    import java.util.Random;
import java.util.Scanner;

    public class NumberGuessingGame1 {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            Random random = new Random();

            int totalRounds = 0;
            int totalWins = 0;
            int totalAttempts = 0;
            boolean playAgain = true;

            System.out.println("Welcome to the Number Guessing Game!");
            System.out.println("I'm thinking of a number between 1 and 100.");

            while (playAgain) {
                totalRounds++;
                int numberToGuess = random.nextInt(100) + 1;
                int attempts = 0;
                int maxAttempts = 10; // Limit of attempts per round
                boolean hasGuessedCorrectly = false;

                System.out.println("\n--- Round " + totalRounds + " ---");
                System.out.println("You have " + maxAttempts + " attempts to guess the number.");

                while (attempts < maxAttempts && !hasGuessedCorrectly) {
                    System.out.print("Enter your guess (1-100): ");

                    // Validate input
                    while (!scanner.hasNextInt()) {
                        System.out.println("Please enter a valid number!");
                        scanner.next(); // Clear invalid input
                        System.out.print("Enter your guess (1-100): ");
                    }

                    int guess = scanner.nextInt();
                    attempts++;

                    if (guess < 1 || guess > 100) {
                        System.out.println("Please enter a number between 1 and 100!");
                    } else if (guess < numberToGuess) {
                        System.out.println("Too low! Try again.");
                        System.out.println("Attempts remaining: " + (maxAttempts - attempts));
                    } else if (guess > numberToGuess) {
                        System.out.println("Too high! Try again.");
                        System.out.println("Attempts remaining: " + (maxAttempts - attempts));
                    } else {
                        hasGuessedCorrectly = true;
                        totalWins++;
                        totalAttempts += attempts;
                        System.out.println("Congratulations! You guessed the number in " + attempts + " attempts!");
                    }
                }

                if (!hasGuessedCorrectly) {
                    System.out.println("Sorry, you've used all your attempts. The number was: " + numberToGuess);
                }

                // Ask if user wants to play another round
                System.out.print("\nWould you like to play another round? (yes/no): ");
                String response = scanner.next();

                if (!response.equalsIgnoreCase("yes") && !response.equalsIgnoreCase("y")) {
                    playAgain = false;
                }
            }

            // Display final statistics
            System.out.println("\n=== Game Over ===");
            System.out.println("Rounds played: " + totalRounds);
            System.out.println("Rounds won: " + totalWins);

            if (totalWins > 0) {
                double averageAttempts = (double) totalAttempts / totalWins;
                System.out.printf("Average attempts per win: %.2f%n", averageAttempts);
            }

            System.out.println("Thanks for playing!");
            scanner.close();
        }
    }

