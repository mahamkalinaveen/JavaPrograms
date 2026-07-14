//demo for abstract class
abstract class Animal {

    // Abstract method
    abstract void sound();

    // Concrete method
    void sleep() {
        System.out.println("Animal is sleeping");
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

public class AbstractClassDemo {

    public static void main(String[] args) {

        Animal a = new Dog();
		//Animal b = new Animal(); // cannot be instantiateds

        a.sound();
        a.sleep();
    }
}