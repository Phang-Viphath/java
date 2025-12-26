package Lessen;
public class main17 {
    public static void main(String[] args) {
        int j = 50;
        double sum;
        if (j <= 50) {
            sum = j * 300;
            sum = 6000 + sum + (sum * 0.20);
        } else if (j <= 75) {
            sum = j * 400;
            sum = sum + (sum * 0.20);
        } else if (j <= 100) {
            sum = j * 500;
            sum = sum + (sum * 0.20);
        } else {
            sum = j * 600;
            sum = sum + (sum * 0.20);
        }
        double total = sum;
        System.out.println("Total is " + total);
    }
}
