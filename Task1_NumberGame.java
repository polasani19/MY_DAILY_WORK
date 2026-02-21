import java.util.Random;
import java.util.Scanner;

public class Task1_NumberGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        boolean playAgain = true;
        int totalScore = 0;
        int roundsWon = 0;

        System.out.println("Welcome to the Number Guessing Game!");

        while (playAgain) {
            int targetNumber = random.nextInt(100) + 1;
            int maxAttempts = 7;
            int attemptsTaken = 0;
            boolean guessedCorrectly = false;

            System.out.println("\nI have generated a random number between 1 and 100.");
            System.out.println("You have " + maxAttempts + " attempts to guess it.");

            while (attemptsTaken < maxAttempts && !guessedCorrectly) {
                System.out.print("\nEnter your guess: ");
                
                // Input validation
                while (!scanner.hasNextInt()) {
                    System.out.print("Invalid input. Please enter a valid number: ");
                    scanner.next(); // Consume invalid input
                }
                int userGuess = scanner.nextInt();
                attemptsTaken++;

                if (userGuess == targetNumber) {
                    guessedCorrectly = true;
                    System.out.println("Congratulations! You've guessed the correct number in " + attemptsTaken + " attempts.");
                    // Score calculation: higher score for fewer attempts
                    int roundScore = (maxAttempts - attemptsTaken + 1) * 10;
                    totalScore += roundScore;
                    roundsWon++;
                    System.out.println("Round Score: " + roundScore);
                } else if (userGuess < targetNumber) {
                    System.out.println("Too low! Try a higher number. Attempts remaining: " + (maxAttempts - attemptsTaken));
                } else {
                    System.out.println("Too high! Try a lower number. Attempts remaining: " + (maxAttempts - attemptsTaken));
                }
            }

            if (!guessedCorrectly) {
                System.out.println("\nOut of attempts! The correct number was: " + targetNumber);
            }

            System.out.println("\nCurrent Score: " + totalScore + " (Rounds Won: " + roundsWon + ")");
            System.out.print("\nDo you want to play again? (yes/no): ");
            String response = scanner.next().toLowerCase();
            playAgain = response.equals("yes") || response.equals("y");
        }

        System.out.println("\nThank you for playing!");
        System.out.println("Final Score: " + totalScore);
        System.out.println("Total Rounds Won: " + roundsWon);
        scanner.close();
    }
}
