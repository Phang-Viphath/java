package Lessen;
// ៨.សរសេរកូដឆែកមើលថាតើលេខដែលបានបញ្ចូលចែកដាច់នឹង៣ឬអត់ ។
// import java.util.Scanner;
// public class Main7 {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         int number;
//         System.out.print("Enter a number: ");
//         number = sc.nextInt();

//         if(number % 3 == 0) {
//             System.out.println("True");
//         } else {
//             System.out.println("False");
//         }
//     }
// }
// ៩.សរសេរកូដឆែកមើលថាតើលេខដែលបានបញ្ចូលជាលេខគូ ឬសេស ។

// លទ្ធផលដែលចង់បាន
// Input number: 10
// 10 is even number

// import java.util.Scanner;
// public class Main7 {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         int number;
//         System.out.print("Enter a number: ");
//         number = sc.nextInt();

//         if(number % 2 == 0) {
//             System.out.println(number + " is even number");
//         } else {
//             System.out.println(number + " is odd number");
//         }
//     }
// }
// លទ្ធផលដែលចង់បាន
// Input character: a
// a is vowel

import java.util.Scanner;
public class main9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char character;
        System.out.print("Enter a character: ");
        character = sc.next().charAt(0);

        if(character == 'A' || character == 'a' || character == 'u' || character == 'U'
           || character == 'E' || character == 'e' || character == 'i' || character == 'I'
           || character == 'O' || character == 'o') {
            System.out.println(character + " is Vowel");
        } else {
            System.out.println(character + " a is Consoact");
        }

        // if(character == 'A' || character == 'a') {
        //     System.out.println(character + " is Vowel");
        // } else if(character == 'u' || character == 'U') {
        //     System.out.println(character + " is Vowel");
        // } else if(character == 'I' || character == 'i') {
        //     System.out.println(character + " is Vowel");
        // } else if(character == 'O' || character == 'o') {
        //     System.out.println(character + " is Vowel");
        // } else if(character == 'E' || character == 'e') {
        //     System.out.println(character + " is Vowel");
        // } else {
        //     System.out.println(character + " is Consoant");
        // }

    }
}