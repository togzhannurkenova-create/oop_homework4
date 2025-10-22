
class Vehicle {
    public void startEngine() {
        System.out.println("The vehicle's engine starts.");
    }

    public void stopEngine() {
        System.out.println("The vehicle's engine stops.");
    }
}

class Car extends Vehicle {
    @Override
    public void startEngine() {
        System.out.println("The car engine starts with a smooth purr.");
    }

    @Override
    public void stopEngine() {
        System.out.println("The car engine stops quietly.");
    }
}

class Motorcycle extends Vehicle {
    @Override
    public void startEngine() {
        System.out.println("The motorcycle engine starts with a loud rev!");
    }

    @Override
    public void stopEngine() {
        System.out.println("The motorcycle engine stops with a rumble.");
    }
}

public class Main {
    public static void main(String[] args) {
        Car car = new Car();
        Motorcycle motorcycle = new Motorcycle();

        System.out.println("Car:");
        car.startEngine();
        car.stopEngine();

        System.out.println("\nMotorcycle:");
        motorcycle.startEngine();
        motorcycle.stopEngine();
    }
}
