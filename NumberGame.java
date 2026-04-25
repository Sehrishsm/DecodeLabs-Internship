import java.util.Random;
import java.util.Scanner;

public class NumberGame {
    public static void main(String[] args) {
        // Initialize utilities for input and random generation
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        boolean keepPlaying = true;

        System.out.println("Welcome to the Number Game! ");
        System.out.println("Try to guess the number between 1 and 100.");
        System.out.println("You have 10 attempts to guess correctly.\n");

        // Outer Loop: Handles "Multiple Rounds" enhancement

        while (keepPlaying) {
            // 1. Generate a random number between 1 and 100
            // random.nextInt(100) gives 0-99, so we add 1 to get 1-100

            int targetNumber = random.nextInt(100) + 1;
            int attempts = 0;
            int maxAttempts = 10; // Optional Enhancement: Limit attempts
            boolean guessedCorrectly = false;

            System.out.println("New Round Started!");

            // Inner Loop: Handles the guessing logic until correct or max attempts

            while (attempts < maxAttempts) {
                System.out.println("Enter your guess: ");

                if (scanner.hasNextInt()) {
                    int userGuess = scanner.nextInt();
                    attempts++;
                    // 2. Provide Feedback: Conditionals (If/Else)
                    if (userGuess == targetNumber) {
                        System.out.println("Correct Number was: " + targetNumber + ".");
                        System.out.println("Congratulations! You've guessed the number in " + attempts + " attempts.");
                        guessedCorrectly = true;
                        break; // Exit the guessing loop if correct
                    } else if (userGuess < targetNumber) {
                        System.out.println("Too low! Try again.");
                    } else {
                        System.out.println("Too high! Try again.");
                    }
                    // Optional Enhancement: Show remaining attempts
                    System.out.println("Atempts left: " + (maxAttempts - attempts));
                } else {
                    // Handle invalid input (e.g., letters or symbols)
                    System.out.println("Invalid input. Please enter a number between 1 and 100.");
                    scanner.next(); // Clear the invalid input
                }
            }
            // If loop finishes but they didn't guess correctly
            if (!guessedCorrectly) {
                System.out.println("Game Over! The correct number was: " + targetNumber + ".");
            }
            // Ask to play again
            System.out.println("Do you want to play again? (yes/no)");
            String response = scanner.next().toLowerCase();
            if (!response.equals("yes") && !response.equals("y")) {
                keepPlaying = false;

            }
            System.out.println("---------------");
        }
        System.out.println("Thanks for playing the Number Game! Goodbye!");
        scanner.close();
    }
}