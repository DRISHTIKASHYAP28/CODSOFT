package Task1_NumberGame;

import java.util.Random;
import java.util.Scanner;

public class NumberGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();
        System.out.println("=== Number Guessing Game ===");

        boolean playAgain = true;
        while (playAgain) {
            int secret = rnd.nextInt(100) + 1; // 1..100
            int attempts = 0;
            int maxAttempts = 10; // change as you like
            System.out.println("I have chosen a number between 1 and 100. You have " + maxAttempts + " attempts.");

            boolean correct = false;
            while (attempts < maxAttempts) {
                attempts++;
                System.out.print("Attempt " + attempts + " - Enter your guess: ");
                int guess;
                try {
                    guess = Integer.parseInt(sc.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid integer.");
                    attempts--;
                    continue;
                }

                if (guess == secret) {
                    System.out.println("Correct! You guessed the number in " + attempts + " attempts.");
                    correct = true;
                    break;
                } else if (guess < secret) {
                    System.out.println("Too low.");
                } else {
                    System.out.println("Too high.");
                }
            }

            if (!correct) {
                System.out.println("Out of attempts! The number was: " + secret);
            }

            System.out.print("Play again? (y/n): ");
            String ans = sc.nextLine().trim().toLowerCase();
            playAgain = ans.equals("y") || ans.equals("yes");
        }

        System.out.println("Thanks for playing!");
        sc.close();
    }
}