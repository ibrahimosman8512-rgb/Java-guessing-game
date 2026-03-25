import java.util.Random;
import java.util.Scanner;

public class GuessingGameAdvanced {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();
        boolean playAgain = true;

        System.out.println("🎮 Welcome to the Advanced Number Guessing Game!");

        while (playAgain) {
            System.out.println("\nChoose Difficulty:");
            System.out.println("1. Easy (1 - 50)");
            System.out.println("2. Medium (1 - 100)");
            System.out.println("3. Hard (1 - 200)");
            System.out.print("Enter choice: ");

            int choice = input.nextInt();
            int maxRange;

            if (choice == 1) {
                maxRange = 50;
            } else if (choice == 2) {
                maxRange = 100;
            } else {
                maxRange = 200;
            }

            int numberToGuess = random.nextInt(maxRange) + 1;
            int guess = 0;
            int attempts = 0;

            System.out.println("\nI have picked a number between 1 and " + maxRange);

            while (guess != numberToGuess) {
                System.out.print("Enter your guess: ");
                guess = input.nextInt();
                attempts++;

                if (guess < numberToGuess) {
                    System.out.println("📉 Too low!");
                } else if (guess > numberToGuess) {
                    System.out.println("📈 Too high!");
                } else {
                    System.out.println("🎉 Correct! You guessed it in " + attempts + " attempts.");
                }
            }

            System.out.print("\nDo you want to play again? (yes/no): ");
            String response = input.next();

            if (!response.equalsIgnoreCase("yes")) {
                playAgain = false;
                System.out.println("👋 Thanks for playing!");
            }
        }

        input.close();
    }
}