public class MyMath {
    public int minOf(int a, int b) {
        int min = a;
        if (b < min) {
            min = b;
        }
        return min;
    }
    public static void main(String[] args) {
        MyMath m = new MyMath();
        System.out.println(m.minOf(5, 2));
    }
}