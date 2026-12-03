/*
(a) Method overloading occurs when two or more methods
have the same name but different parameters.
It is resolved at compile time.

Method overriding occurs when a subclass provides
its own implementation of a method already defined
in the parent class.
It is resolved at runtime.
*/

// Parent class
public class Shape {

    public double area() {
        return 0;
    }

    public String name() {
        return "Shape";
    }

    // (c) Find the shape with the largest area
    public static Shape largest(Shape[] shapes) {

        if (shapes == null || shapes.length == 0) {
            return null;
        }

        Shape biggest = shapes[0];

        for (int i = 1; i < shapes.length; i++) {

            if (shapes[i].area() > biggest.area()) {
                biggest = shapes[i];
            }
        }

        return biggest;
    }

    /*
    Explanation:

    The method compares the areas of all shapes and
    returns the shape with the largest area.

    It works for future shape types because of
    polymorphism. Any new class that extends Shape
    and overrides area() can be used without changing
    the largest() method.
    */

    // Main method to test the program
    public static void main(String[] args) {

        Shape[] shapes = {
            new Circle(5),
            new Square(4),
            new Triangle(6, 8)
        };

        for (Shape shape : shapes) {
            System.out.println(shape.name() + " area: " + shape.area());
        }

        Shape biggest = largest(shapes);

        System.out.println("Largest shape: " + biggest.name());
        System.out.println("Largest area: " + biggest.area());
    }
}

// Circle subclass
class Circle extends Shape {

    double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public String name() {
        return "Circle";
    }
}

// Square subclass
class Square extends Shape {

    double side;

    public Square(double side) {
        this.side = side;
    }

    @Override
    public double area() {
        return side * side;
    }

    @Override
    public String name() {
        return "Square";
    }
}

// Triangle subclass
class Triangle extends Shape {

    double base;
    double height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public double area() {
        return 0.5 * base * height;
    }

    @Override
    public String name() {
        return "Triangle";
    }
}