import java.util.Scanner;
import java.util.Random;

public class homework {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int random_number = random.nextInt(100) + 1;
        int guess;

        String green = "\033[32m";
        System.out.println(green);
        
        System.out.println("\033[H\033[2J");
        
        System.out.println("Welcome to the Guess the Number Game!");
        System.out.println("I'm thinking of a number between 1 and 100.");
        for( int i = 0; i < 10 ; i++ ){
            System.out.print("Please input number : ");
            guess = scanner.nextInt();
            if(guess == random_number){
                System.out.println("You Win!");
            }else if(guess < random_number){
                System.out.println("big.");
            }else{
                System.out.println("Small.");
            }
        }
        System.out.println("You lose!");
        scanner.close();
    }
}