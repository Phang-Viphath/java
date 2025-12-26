import java.util.Scanner;
public class static_area {

    public static double area_static(double l, double w) {
        return l * w;
    }
    public double area_not_static(double l, double w) {
        return l * w;
    }

    public static void main(String[] args) {
        // static
        Scanner sc = new Scanner(System.in);
        double l;
        System.out.print("Enter length: ");
        l = sc.nextDouble();
        double w;
        System.out.print("Enter width: ");
        w = sc.nextDouble();
        double area_static = static_area.area_static(l, w);
        System.out.println("Area static : " + area_static);

        // non-static
        static_area sa = new static_area();
        double l1;
        System.out.print("Enter length: ");
        l1 = sc.nextDouble();
        double w1;
        System.out.print("Enter width: ");
        w1 = sc.nextDouble();

        double area_not_static = sa.area_not_static(l1, w1);
        System.out.println("Area non-static : " + area_not_static);

        sc.close();
    }
}
