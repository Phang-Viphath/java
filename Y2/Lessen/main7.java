
// យើងមាន int number=? ។ ប្រសិនបើ៖
// number = 1 បង្ហាញ One
// number = 2 បង្ហាញ Two
// number = 3 បង្ហាញ Three
// number = 4 បង្ហាញ Four
// …
// number = 10 បង្ហាញ Ten

import java.util.Scanner;
public class main7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number;
        System.out.print("Enter a number: ");
        number = scanner.nextInt();
        if(number == 1){
            System.out.println("One");
        }else if(number == 2){
            System.out.println("Two");
        }else if(number == 3){
            System.out.println("Three");
        }else if(number == 4){
            System.out.println("Four");
        }else if(number == 5){
            System.out.println("Five");
        } else if(number == 6){
            System.out.println("Six");
        } else if(number == 7){
            System.out.println("Seven");
        } else if(number == 8){
            System.out.println("Eight");
        } else if(number == 9){
            System.out.println("Nine");
        } else if(number == 10){
            System.out.println("Ten");
        } else{
            System.out.println("Invalid input");
        }
        scanner.close();
    }
}