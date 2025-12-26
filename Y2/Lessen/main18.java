//Class Practice:
    // Rectangle
    // Define a struct named Rectangle with:
    // float length
    // float width
    // Write functions to:
    // Calculate and return the area of a rectangle.
    // Calculate and return the perimeter of a rectangle.

    // Create Rectangle r which has length = 10, width = 5
    // Create Rectangle r2 which has length = 15, width = 7
    // Print area and perimeter of both rectangle.
public class main18 {
    static class Rectangle {
        float length;
        float width;

        public Rectangle(float length, float width) {
            this.length = length;
            this.width = width;
        }

        public float calculateArea() {
            return length * width;
        }

        public float calculatePerimeter() {
            return 2 * (length + width);
        }
    }
    public static void main(String[] args) {
        Rectangle r = new Rectangle(10, 5);
        Rectangle r2 = new Rectangle(15, 7);

        System.out.println("Area of rectangle r: " + r.calculateArea());
        System.out.println("Perimeter of rectangle r: " + r.calculatePerimeter());

        System.out.println("Area of rectangle r2: " + r2.calculateArea());
        System.out.println("Perimeter of rectangle r2: " + r2.calculatePerimeter());

    }
}
