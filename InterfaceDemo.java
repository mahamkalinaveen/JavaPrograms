//demo for abstract class
interface Animal {

    // Abstract method //abstract keyword not required (public abstract)
    void sound();  
}

class Dog implements Animal {

    @Override
	//method should be public
    public void sound() {
        System.out.println("Dog barks");
    }
}

class Cat implements Animal {

    @Override
    public void sound() {
        System.out.println("Cat meows");
    }
}

public class InterfaceDemo {

    public static void main(String[] args) {

        Animal a = new Dog();
		Animal b = new Cat(); 

        a.sound();
        b.sound();
    }
}