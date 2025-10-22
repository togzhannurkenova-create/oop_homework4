
class Shape {
    public void draw() {
        System.out.println("Drawing a shape...");
    }

    public double calculateArea() {
        return 0;
    }
}

class Circle extends Shape {
    double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a circle...");
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Square extends Shape {
    double side;

    public Square(double side) {
        this.side = side;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a square...");
    }

    @Override
    public double calculateArea() {
        return side * side;
    }
}

class Triangle extends Shape {
    double base, height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a triangle...");
    }

    @Override
    public double calculateArea() {
        return 0.5 * base * height;
    }
}

public class Main {
    public static void main(String[] args) {
        Circle circle = new Circle(5);
        Square square = new Square(4);
        Triangle triangle = new Triangle(6, 3);

        System.out.println("Circle:");
        circle.draw();
        System.out.println("Area: " + circle.calculateArea());

        System.out.println("\nSquare:");
        square.draw();
        System.out.println("Area: " + square.calculateArea());

        System.out.println("\nTriangle:");
        triangle.draw();
        System.out.println("Area: " + triangle.calculateArea());
    }
}
