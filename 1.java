class Animal {
    public void Sound() {
        System.out.println("Some generic animal sound");
    }
}

class Bird extends Animal {
    @Override
    public void Sound() {
        System.out.println("Chirp chirp");
    }
}

class Cat extends Animal {
    @Override
    public void Sound() {
        System.out.println("Meow meow");
    }
}

public class Main {
    public static void main(String[] args) {
        Animal a = new Animal();
        Bird b = new Bird();
        Cat c = new Cat();

        a.Sound();
        b.Sound();
        c.Sound();
    }
}
