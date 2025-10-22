
class Animal {
    public void move() {
        System.out.println("The animal moves in some way.");
    }

    public void makeSound() {
        System.out.println("The animal makes a sound.");
    }
}

class Bird extends Animal {
    @Override
    public void move() {
        System.out.println("The bird flies in the sky.");
    }

    @Override
    public void makeSound() {
        System.out.println("The bird chirps melodiously!");
    }
}


class Panthera extends Animal {
    @Override
    public void move() {
        System.out.println("The panthera prowls gracefully on the ground.");
    }

    @Override
    public void makeSound() {
        System.out.println("The panthera roars loudly!");
    }
}
public class Main {
    public static void main(String[] args) {
        Bird bird = new Bird();
        Panthera panthera = new Panthera();

        System.out.println("Bird:");
        bird.move();
        bird.makeSound();

        System.out.println("\nPanthera:");
        panthera.move();
        panthera.makeSound();
    }
}
