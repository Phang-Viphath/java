import java.util.Scanner;
import java.util.Random;
public class homework6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Welcome to the Coin Toss Game!");
        System.out.print("Guess the coin toss (heads/tails): ");
        String userGuess = scanner.nextLine().toLowerCase();

        int coin = random.nextInt(2);
        String result = (coin == 0) ? "heads" : "tails";

        System.out.println("Flipping the coin...");
        System.out.println("It's " + result + "!");

        if (userGuess.equals(result)) {
            System.out.println("Congratulations! You guessed correctly.");
        } else {
            System.out.println("Sorry! Your guess was wrong.");
        }

        scanner.close();
    }
}
