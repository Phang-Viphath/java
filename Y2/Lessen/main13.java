package Lessen;
import java.util.Scanner;
public class main13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int kilo;
        System.out.print("Enter Kilo: ");
        kilo = sc.nextInt();

        double price;
        double price_total;
        if(kilo == 50){
            price = kilo * 300;
            price_total = 6000 + price + price * 0.20;
        }else if(kilo == 75){
            price = kilo * 400;
            price_total = price + price * 0.20;
        } else if(kilo == 100){
            price = kilo * 500;
            price_total = price + price * 0.20;
        } else if(kilo == 250){
            price = kilo * 600;
            price_total = price + price * 0.20;
        } else {
            price = kilo * 700;
            price_total = price + price * 0.20;
        }

        System.out.println("Total Price: " + price_total);
    }
}
