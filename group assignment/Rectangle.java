public class Rectangle {

    /*
    (a) A constructor is a special member of a class
    used to initialize objects.

    Two differences:

    1. A constructor has the same name as its class,
       while an ordinary method can have any valid name.

    2. A constructor has no return type, while an
       ordinary method has a return type or void.
    */

    double width;
    double height;

    // (b) Constructor for a 1 x 1 rectangle
    public Rectangle() {
        this(1, 1);
    }

    // Constructor for a square
    public Rectangle(double side) {
        this(side, side);
    }

    // Constructor for a rectangle
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    // (c) Calculate area
    public double area() {
        return width * height;
    }

    // Calculate perimeter
    public double perimeter() {
        return 2 * (width + height);
    }

    // Scale both dimensions equally
    public void scale(double factor) {
        width *= factor;
        height *= factor;
    }

    // Scale dimensions separately
    public void scale(double fx, double fy) {
        width *= fx;
        height *= fy;
    }

    // Main method to test the program
    public static void main(String[] args) {

        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle(5);
        Rectangle r3 = new Rectangle(4, 6);

        System.out.println("Rectangle 1 area: " + r1.area());
        System.out.println("Rectangle 2 area: " + r2.area());
        System.out.println("Rectangle 3 area: " + r3.area());

        System.out.println("Rectangle 3 perimeter: " + r3.perimeter());

        r3.scale(2);

        System.out.println("Area after scaling: " + r3.area());
    }
    
    
}
