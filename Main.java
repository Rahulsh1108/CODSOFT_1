import java.util.Random;
import java.util.Scanner;

public class Main {
    private static final int MAX_ATTEMPTS = 7;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int totalScore = 0;
        boolean playAgain;

        System.out.println("=================================");
        System.out.println("       NUMBER GUESSING GAME");
        System.out.println("=================================");

        do {
            int secretNumber = random.nextInt(100) + 1;
            int attemptsLeft = MAX_ATTEMPTS;
            boolean guessedCorrectly = false;

            System.out.println("\nI have selected a number between 1 and 100.");
            System.out.println("You have " + MAX_ATTEMPTS + " attempts.");

            while (attemptsLeft > 0) {
                System.out.print("\nEnter your guess: ");

                if (!sc.hasNextInt()) {
                    System.out.println("Please enter a valid whole number.");
                    sc.next();
                    continue;
                }

                int guess = sc.nextInt();

                if (guess < 1 || guess > 100) {
                    System.out.println("Enter a number from 1 to 100.");
                    continue;
                }

                attemptsLeft--;

                if (guess == secretNumber) {
                    guessedCorrectly = true;
                    int roundScore = attemptsLeft + 1;
                    totalScore += roundScore;
                    System.out.println("Correct! You guessed the number.");
                    System.out.println("Attempts used: " + (MAX_ATTEMPTS - attemptsLeft));
                    System.out.println("Points earned: " + roundScore);
                    break;
                } else if (guess < secretNumber) {
                    System.out.println("Too low! Try a higher number.");
                } else {
                    System.out.println("Too high! Try a lower number.");
                }

                System.out.println("Attempts remaining: " + attemptsLeft);
            }

            if (!guessedCorrectly) {
                System.out.println("\nGame over! The correct number was " + secretNumber + ".");
            }

            System.out.println("Your total score: " + totalScore);
            System.out.print("\nWould you like to play again? (yes/no): ");
            playAgain = sc.next().equalsIgnoreCase("yes");

        } while (playAgain);

        System.out.println("\nThanks for playing!");
        System.out.println("Final score: " + totalScore);
        sc.close();
    }
}
