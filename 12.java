class Shape {
    public void draw() {
        System.out.println("Drawing a shape...");
    }

    public double calculateArea() {
        return 0.0;
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a circle.");
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Cylinder extends Circle {
    private double height;

    public Cylinder(double radius, double height) {
        super(radius);
        this.height = height;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a cylinder.");
    }

    @Override
    public double calculateArea() {
        double radius = super.calculateArea() / Math.PI; // area = πr² → r² = area/π
        radius = Math.sqrt(radius);
        // Total surface area = 2πr(h + r)
        return 2 * Math.PI * radius * (height + radius);
    }
}

public class Main {
    public static void main(String[] args) {
        Shape circle = new Circle(5);
        Shape cylinder = new Cylinder(5, 10);

        circle.draw();
        System.out.println("Circle area: " + circle.calculateArea());

        cylinder.draw();
        System.out.println("Cylinder surface area: " + cylinder.calculateArea());
    }
}
