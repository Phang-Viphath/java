package Lessen;
import java.util.Scanner;
public class main15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int score = 0;
        System.out.println("Enter your score");
        score=sc.nextInt();
        if(score >=50){
            System.out.println("Pass");
        }else{
            System.out.println("Fail");
        } 
    }
}
