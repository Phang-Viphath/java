package Lessen;
// ១២. សរសេរកូដឆែកមើលថាតើមុំនៃត្រីកោណដែលបានបញ្ចូលត្រឹមត្រូវឬអត់ ។

// Hint: មុំទាំងបីនៃត្រីកោណបូកបញ្ចូលគ្នាស្មើនឹង៣៦០ ដឺក្រេ ។
// លទ្ធផលដែលចង់បាន
// Input first angle: 60
// Input second angle: 30
// Input third angle: 90
// The triangle is valid

import java.util.Scanner;
public class main10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int angle1, angle2, angle3;
        System.out.print("Input first angle: ");
        angle1 = sc.nextInt();
        System.out.print("Input second angle: ");
        angle2 = sc.nextInt();
        System.out.print("Input third angle: ");
        angle3 = sc.nextInt();

        int sum_angle = angle1 + angle2 + angle3;

        if (sum_angle == 180) {
            System.out.println("The triangle is valid");
        } else {
            System.out.println("The triangle is not valid");
        }
    }
}