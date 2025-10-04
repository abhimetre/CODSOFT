import java.util.Random;
import java.util.Scanner;

public class Task1{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();
        int score = 0;
        String playAgain;

        System.out.println("🎲 Welcome to the Multi-Round Number Guessing Game!");

        do {
            int randomNum = rand.nextInt(100) + 1;
            int attemptsLeft = 7;
            boolean guessedCorrectly = false;

            System.out.println("\n🔢 A new number has been generated between 1 and 100.");
            System.out.println("You have " + attemptsLeft + " attempts to guess it.");

            while (attemptsLeft > 0) {
                System.out.print("Enter your guess: ");
                int guess = scanner.nextInt();
                attemptsLeft--;

                if (guess < randomNum) {
                    System.out.println("Too low! 📉 Attempts left: " + attemptsLeft);
                } else if (guess > randomNum) {
                    System.out.println("Too high! 📈 Attempts left: " + attemptsLeft);
                } else {
                    System.out.println("🎉 Correct! You guessed the number.");
                    score++;
                    guessedCorrectly = true;
                    break;
                }
            }

            if (!guessedCorrectly) {
                System.out.println("❌ You've run out of attempts. The number was: " + randomNum);
            }

            System.out.println("🏅 Your current score: " + score);
            System.out.print("Do you want to play another round? (yes/no): ");
            playAgain = scanner.next().toLowerCase();

        } while (playAgain.equals("yes"));

        System.out.println("\n🎮 Game Over! Final Score: " + score);
        scanner.close();
    }
}
