package Lessen;
// ១៥.សរសេរកូដឲ្យអ្នកប្រើប្រាស់បញ្ចូលពិន្ទុចំនួន៥មុខ រួចគណនានិទ្ទេស ។ តាមរូបមន្តដូចខាងក្រោម៖

// ប្រសិនបើ average >= 90 បង្ហាញ A
// ប្រសិនបើ average >= 80 បង្ហាញ B
// ប្រសិនបើ average >= 70 បង្ហាញ C
// ប្រសិនបើ average >= 60 បង្ហាញ D
// ប្រសិនបើ average >= 40 បង្ហាញ E
// ប្រសិនបើ average < 40 បង្ហាញ F

import java.util.Scanner;
public class main11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int score1, score2, score3, score4, score5;
        System.out.print("Enter a score2 : ");
        score1 = sc.nextInt();
        System.out.print("Enter a score2 : ");
        score2 = sc.nextInt();
        System.out.print("Enter a score3 : ");
        score3 = sc.nextInt();
        System.out.print("Enter a score4 : ");
        score4 = sc.nextInt();
        System.out.print("Enter a score5 : ");
        score5 = sc.nextInt();

        double average = (score1 + score2 + score3 + score4 + score5) / 5;

        System.out.println("Average : " + average);

        if(average >= 90){
            System.out.println("Grade A");
        }else if(average >= 80){
            System.out.println("Grade B");
        }else if(average >= 70){
            System.out.println("Grade C");
        }else if(average >= 60){
            System.out.println("Grade D");
        } else if(average >= 50){
            System.out.println("Grade E");
        } else{
            System.out.println("Grade F");
        }
    }
}
