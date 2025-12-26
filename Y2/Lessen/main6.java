package Lessen;
// ៣. សរសេរកូដបង្ហាញថ្ងៃប្រចាំសប្ដាហ៍៖
// យើងមាន int day=5 ។ ប្រសិនបើ៖
// day = 1 បង្ហាញ Monday
// day = 2 បង្ហាញ Tuesday
// day = 3 បង្ហាញ Wednesday
// day = 4 បង្ហាញ Thursday
// day = 5 បង្ហាញ Friday
// day = 6 បង្ហាញ Saturday
// day = 7 បង្ហាញ Sunday

import java.util.Scanner;
public class main6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int day = 5;
        if(day == 1) {
            System.out.println("Monday");
        }else if(day == 2) {
            System.out.println("Tuesday");
        }else if(day == 3){
            System.out.println("Wednesday");
        }else if(day == 4){
            System.out.println("Thursday");
        }else if(day == 5){
            System.out.println("Friday");
        }else if(day == 6){
            System.out.println("Saturday");
        }else if(day == 7){
            System.out.println("Sunday");
        }else{
            System.out.println("Invalid input");
        }
    }
}