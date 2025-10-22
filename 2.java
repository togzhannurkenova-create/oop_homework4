class Vehicle {
    protected int speed = 0;

    public void speedUp() {
        speed += 10;
        System.out.println("Vehicle speed increased to " + speed + " km/h");
    }
}
class Car extends Vehicle {
    @Override
    public void speedUp() {
        speed += 30; // Cars accelerate faster
        System.out.println("Car speed increased to " + speed + " km/h");
    }
}

class Bicycle extends Vehicle {
    @Override
    public void speedUp() {
        speed += 5; // Bicycles accelerate slower
        System.out.println("Bicycle speed increased to " + speed + " km/h");
    }
}

public class Main {
    public static void main(String[] args) {
        Vehicle v = new Vehicle();
        Car c = new Car();
        Bicycle b = new Bicycle();

        v.speedUp(); 
        c.speedUp(); 
        b.speedUp(); 
    }
}
