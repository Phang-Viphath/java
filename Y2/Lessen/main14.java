package Lessen;
// ៥. សរសេរកូដបម្លែងពិន្ទុទៅនិទ្ទេស៖

// យើងមាន int score=? ។ ប្រសិនបើ៖

// Score >= 90 បង្ហាញ និទ្ទេសA
// Score >= 80 បង្ហាញ និទ្ទេសB
// Score >= 70 បង្ហាញ និទ្ទេសC
// Score >= 60 បង្ហាញ និទ្ទេសD
// Score >= 50 បង្ហាញ និទ្ទេសE
// Score <50 បង្ហាញ និទ្ទេសF
import java.util.Scanner;
public class main14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int score;
        System.out.print("Enter your score : ");
        score = sc.nextInt();
        if (score >= 90) {
            System.out.println("A");
        } else if (score >= 80) {
            System.out.println("B");
        } else if (score >= 70) {
            System.out.println("C");
        } else if (score >= 60) {
            System.out.println("D");
        } else if (score >= 50) {
            System.out.println("E");
        } else {
            System.out.println("F");
        }
    }
}
