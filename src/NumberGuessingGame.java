import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {

    public static void startGame() {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int secretNumber = rand.nextInt(100) + 1;
        int guess = 0;
        int attempts = 0;

        System.out.println("Guess a number between 1 and 100");

        while (guess != secretNumber) {
            System.out.print("Enter your guess: ");

            // Input validation
            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number!");
                sc.next(); // discard invalid input
                continue;
            }

            guess = sc.nextInt();
            attempts++;

            if (guess > secretNumber) {
                System.out.println("Too high!");
            } else if (guess < secretNumber) { // ✅ FIXED `<va`
                System.out.println("Too low!");
            } else {
                System.out.println(
                        "Correct! You guessed it in " + attempts + " attempts.");
            }
        }

        sc.close();
    }
}
