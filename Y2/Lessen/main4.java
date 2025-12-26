package Lessen;
import java.util.Scanner;
public class main4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i;
        System.out.print("Enter a number: ");
        i = sc.nextInt();
        if(i > 50) {
            System.out.println("true");
        }else{
            System.out.println("false");
        }
        System.out.println("Done!");
    }
}

//   true  ||  false = true
//   true  ||  true = true
//   false  ||  false = false

//   true  &&  false = false
//   false  &&  false = false
//   false  &&  true = false
//   true  &&  true = true
