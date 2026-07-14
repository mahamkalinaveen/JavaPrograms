//InheritanceDemo with access specifiers

class Parent {

    public int a = 10;

    protected int b = 20;

    int c = 30;          // default

    private int d = 40;

    public void display() {

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
    }
}

class Child extends Parent {

    void show() {

        System.out.println(a);   // Accessible
        System.out.println(b);   // Accessible
        System.out.println(c);   // Accessible (same package)
        //System.out.println(d); // Error
    }
}

public class InheritanceDemo2 {

    public static void main(String[] args) {

        Child obj = new Child();

        obj.show();
    }
}