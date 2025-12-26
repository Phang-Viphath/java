package Lessen;
import java.util.Scanner;
public class main3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int age;
        System.out.print("Enter your age: ");
        age = sc.nextInt();
        if (age >= 18) {
            System.out.println("You’re eligible to vote.");
        } else {
            System.out.println("You’re not eligible to vote.");
        }

        // Task 2: Score evaluation
        System.out.print("Enter your score: ");
        int score = sc.nextInt();
        if (score >= 50) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }

        // Task 3: Day of the week
        System.out.print("Enter the day number (1 to 7): ");
        int day = sc.nextInt();
        switch (day) {
            case 1: System.out.println("Monday"); break;
            case 2: System.out.println("Tuesday"); break;
            case 3: System.out.println("Wednesday"); break;
            case 4: System.out.println("Thursday"); break;
            case 5: System.out.println("Friday"); break;
            case 6: System.out.println("Saturday"); break;
            case 7: System.out.println("Sunday"); break;
            default: System.out.println("Invalid input");
        }

        // Task 4: Number to word conversion
        System.out.print("Enter a number between 1 and 10: ");
        int number = sc.nextInt();
        switch (number) {
            case 1: System.out.println("One"); break;
            case 2: System.out.println("Two"); break;
            case 3: System.out.println("Three"); break;
            case 4: System.out.println("Four"); break;
            case 5: System.out.println("Five"); break;
            case 6: System.out.println("Six"); break;
            case 7: System.out.println("Seven"); break;
            case 8: System.out.println("Eight"); break;
            case 9: System.out.println("Nine"); break;
            case 10: System.out.println("Ten"); break;
            default: System.out.println("Invalid input");
        }

        // Task 5: Score to grade conversion
        System.out.print("Enter your score: ");
        int scoreForGrade = sc.nextInt();
        if (scoreForGrade >= 90) {
            System.out.println("Grade A");
        } else if (scoreForGrade >= 80) {
            System.out.println("Grade B");
        } else if (scoreForGrade >= 70) {
            System.out.println("Grade C");
        } else if (scoreForGrade >= 60) {
            System.out.println("Grade D");
        } else if (scoreForGrade >= 50) {
            System.out.println("Grade E");
        } else {
            System.out.println("Grade F");
        }

        // Task 6: Largest of two numbers
        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();
        if (num1 > num2) {
            System.out.println("Maximum is " + num1);
        } else {
            System.out.println("Maximum is " + num2);
        }

        // Task 7: Largest of three numbers
        System.out.print("Enter first number: ");
        int numA = sc.nextInt();
        System.out.print("Enter second number: ");
        int numB = sc.nextInt();
        System.out.print("Enter third number: ");
        int numC = sc.nextInt();
        int largest = Math.max(numA, Math.max(numB, numC));
        System.out.println("Maximum is " + largest);

        // Task 8: Check divisibility by 3
        System.out.print("Enter number: ");
        int numForDiv = sc.nextInt();
        if (numForDiv % 3 == 0) {
            System.out.println("Number is divisible by 3");
        } else {
            System.out.println("Number is not divisible by 3");
        }

        // Task 9: Check if number is even or odd
        System.out.print("Enter number: ");
        int numForEvenOdd = sc.nextInt();
        if (numForEvenOdd % 2 == 0) {
            System.out.println(numForEvenOdd + " is even number");
        } else {
            System.out.println(numForEvenOdd + " is odd number");
        }

        // Task 10: Check if character is vowel or consonant
        System.out.print("Enter character: ");
        char ch = sc.next().charAt(0);
        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
            ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
            System.out.println(ch + " is vowel");
        } else {
            System.out.println(ch + " is consonant");
        }

        // Task 11: Number of days in a month
        System.out.print("Enter month number: ");
        int month = sc.nextInt();
        switch (month) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                System.out.println("It contains 31 days.");
                break;
            case 4: case 6: case 9: case 11:
                System.out.println("It contains 30 days.");
                break;
            case 2:
                System.out.println("It contains 28 or 29 days.");
                break;
            default:
                System.out.println("Invalid month");
        }

        // Task 12: Check triangle angle validity
        System.out.print("Input first angle: ");
        int angle1 = sc.nextInt();
        System.out.print("Input second angle: ");
        int angle2 = sc.nextInt();
        System.out.print("Input third angle: ");
        int angle3 = sc.nextInt();
        if (angle1 + angle2 + angle3 == 180) {
            System.out.println("The triangle is valid");
        } else {
            System.out.println("The triangle is invalid");
        }

        // Task 13: Check triangle side validity
        System.out.print("Input first side: ");
        int side1 = sc.nextInt();
        System.out.print("Input second side: ");
        int side2 = sc.nextInt();
        System.out.print("Input third side: ");
        int side3 = sc.nextInt();
        if (side1 + side2 > side3 && side1 + side3 > side2 && side2 + side3 > side1) {
            System.out.println("Triangle is valid");
        } else {
            System.out.println("Triangle is invalid");
        }

        // Task 14: Solve quadratic equation
        System.out.print("Input a: ");
        double a = sc.nextDouble();
        System.out.print("Input b: ");
        double b = sc.nextDouble();
        System.out.print("Input c: ");
        double c = sc.nextDouble();
        double discriminant = b * b - 4 * a * c;
        if (discriminant > 0) {
            double root1 = (-b + Math.sqrt(discriminant)) / (2 * a);
            double root2 = (-b - Math.sqrt(discriminant)) / (2 * a);
            System.out.println("Root1: " + root1);
            System.out.println("Root2: " + root2);
        } else if (discriminant == 0) {
            double root = -b / (2 * a);
            System.out.println("Root: " + root);
        } else {
            System.out.println("No real roots");
        }

        // Task 15: Calculate grade from average of 5 subjects
        System.out.print("Input marks of five subjects: ");
        double[] marks = new double[5];
        double total = 0;
        for (int i = 0; i < 5; i++) {
            marks[i] = sc.nextDouble();
            total += marks[i];
        }
        double average = total / 5;
        System.out.println("Average = " + average);
        if (average >= 90) {
            System.out.println("Grade A");
        } else if (average >= 80) {
            System.out.println("Grade B");
        } else if (average >= 70) {
            System.out.println("Grade C");
        } else if (average >= 60) {
            System.out.println("Grade D");
        } else if (average >= 40) {
            System.out.println("Grade E");
        } else {
            System.out.println("Grade F");
        }

        // Task 16: Calculate electricity cost
        System.out.print("Enter the number of kilowatt-hours: ");
        double kWh = sc.nextDouble();
        double cost = 0;
        if (kWh <= 50) {
            cost = kWh * 300;
        } else if (kWh <= 75) {
            cost = kWh * 400;
        } else if (kWh <= 100) {
            cost = kWh * 500;
        } else if (kWh <= 250) {
            cost = kWh * 600;
        } else {
            cost = kWh * 700;
        }
        double totalCost = cost + (cost * 0.20);
        System.out.println("Total cost: " + totalCost);
    }
}
