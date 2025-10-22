
class Animal {
    public void eat() {
        System.out.println("The animal eats food.");
    }

    public void sound() {
        System.out.println("The animal makes a sound.");
    }
}

class Lion extends Animal {
    @Override
    public void eat() {
        System.out.println("The lion eats meat and hunts in the savanna.");
    }

    @Override
    public void sound() {
        System.out.println("The lion roars loudly!");
    }
}

class Tiger extends Animal {
    @Override
    public void eat() {
        System.out.println("The tiger eats meat and hunts alone in the jungle.");
    }

    @Override
    public void sound() {
        System.out.println("The tiger growls fiercely!");
    }
}

class Panther extends Animal {
    @Override
    public void eat() {
        System.out.println("The panther eats meat and hunts silently at night.");
    }

    @Override
    public void sound() {
        System.out.println("The panther snarls deeply!");
    }
}

public class Main {
    public static void main(String[] args) {
        Lion lion = new Lion();
        Tiger tiger = new Tiger();
        Panther panther = new Panther();

        System.out.println("Lion:");
        lion.eat();
        lion.sound();

        System.out.println("\nTiger:");
        tiger.eat();
        tiger.sound();

        System.out.println("\nPanther:");
        panther.eat();
        panther.sound();
    }
}
