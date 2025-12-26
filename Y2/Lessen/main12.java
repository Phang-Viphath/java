package Lessen;
// ១៦. សរសេរកូដគណនាការចំណាយទៅលើថ្ងៃអគ្គិសនីទៅតាមលក្ខខ័ណ្ឌដូចខាងក្រោម៖
// ៥០គីឡូដំបូងតម្លៃ ៣០០រៀល/គីឡូ
// ៧៥គីឡូដំបូងតម្លៃ ៤០០រៀល/គីឡូ
// ១០០គីឡូដំបូងតម្លៃ ៥០០រៀល/គីឡូ
// ២៥០គីឡូដំបូងតម្លៃ ៦០០រៀល/គីឡូ
// លើសពីនេះគឺតម្លៃ ៧០០រៀល/គីឡូ
// តម្លៃដែលត្រូវបង់គឺត្រូវបូកនឹងថ្លៃពន្ធ២០%នៃតម្លៃដែលបានប្រើប្រាស់ ។
import java.util.Scanner;
public class main12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int kilo;
        System.out.print("Enter Kilo: ");
        kilo = sc.nextInt();

        double price;
        double price_total;
        if(kilo == 50){
            price = kilo * 300;
            price_total = 6000 + price + price * 0.20;
        }else if(kilo == 75){
            price = kilo * 400;
            price_total = price + price * 0.20;
        } else if(kilo == 100){
            price = kilo * 500;
            price_total = price + price * 0.20;
        } else if(kilo == 250){
            price = kilo * 600;
            price_total = price + price * 0.20;
        } else {
            price = kilo * 700;
            price_total = price + price * 0.20;
        }

        System.out.println("Total Price: " + price_total);
    }
}
