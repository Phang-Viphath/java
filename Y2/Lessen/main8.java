import java.util.Scanner;
public class main8 {
    // ៦.សរសេរកូដដើម្បីរកលេខដែលធំជាងគេរវាងពីរចំនួន ។

// លទ្ធផលដែលចង់បាន
// Input num1: 10
// Input num2: 20
// Maximum is 20

// ៧.សរសេរកូដដើម្បីរកលេខដែលធំជាងគេរវាង៣ចំនួន ។
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1,num2,num3;
        System.out.print("Input num1: ");
        num1 = sc.nextInt();
        System.out.print("Input num2: ");
        num2 = sc.nextInt();
        System.out.print("Input num3: ");
        num3 = sc.nextInt();

        if(num1 > num2 && num1 > num3){
            System.out.println("Maximum is " + num1);
        }else if(num2 > num1 && num2 > num3){
            System.out.println("Maximum is " + num2);
        }else{
            System.out.println("Maximum is " + num3);
        }
        
        int number;
        System.out.print("Enter a number: ");
        number = sc.nextInt();

        if(number % 3 == 0) {
            System.out.println("True");
        } else {
            System.out.println("False");
        }
        sc.close();
    }
}