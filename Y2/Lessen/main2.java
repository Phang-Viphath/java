package Lessen;
import java.util.Scanner;
public class main2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int month;
        System.out.print("Enter month number: ");
        month = scanner.nextInt();
        if(month == 1) {
            System.out.println("It contains 31 days.");
        } else if(month == 2) {
            System.out.println("It contains 28 or 29 days.");
        } else if(month == 3) { 
            System.out.println("It contains 31 days.");
        } else if(month == 4) {
            System.out.println("It contains 30 days.");
        } else if(month == 5) {
            System.out.println("It contains 31 days.");
        } else if(month == 6) {
            System.out.println("It contains 30 days.");
        } else if(month == 7) {
            System.out.println("It contains 31 days.");
        } else if(month == 8) {
            System.out.println("It contains 31 days.");
        } else if(month == 9) {
            System.out.println("It contains 30 days.");
        } else if(month == 10) {
            System.out.println("It contains 31 days.");
        } else if(month == 11) {
            System.out.println("It contains 30 days.");
        } else if(month == 12) {
            System.out.println("It contains 31 days.");
        } else {
            System.out.println("Invalid input");
        }
    }
}
