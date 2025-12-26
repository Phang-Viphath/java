package Lessen;
// ២. ទទួលយកការបញ្ចូលscoreពីអ្នកប្រើប្រាស់ រួចបង្ហាញទៅតាមលក្ខខ័ណ្ឌដូចខាងក្រោម៖
// ប្រសិនបើscore ធំឬស្មើនឹង៥០ បង្ហាញ ជាប់
// ប្រសិនបើ score<50 បង្ហាញ ធ្លាក់

import java.util.Scanner;
public class main5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int score = 0;
        System.out.print("Enter your score: ");
        score = sc.nextInt();
        if(score >= 50){
            System.out.println("Score : D");
        }else{
            System.out.println("Score : F");
        }
    }
}
