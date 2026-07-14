class Employee {

    String name;

    void work(){
        System.out.println("Working");
    }
}


class Developer extends Employee {

    void code(){
        System.out.println("Writing code");
    }
}


class Manager extends Employee {

    void manage(){
        System.out.println("Managing team");
    }
}

public class InheritanceDemo{
	public static void main(String s[]){
		Manager abc = new Manager();
		abc.manage();
		
		Employee ab = new Developer(); //Upcasting ;child object can be referred to by a parent reference.
		ab.work();
		//ab.code(); //error reference type decides which method can be called
		
		Developer a = new Developer();
		a.code();
		
		//Developer b = new Employee(); // Error
		
		Developer c = (Developer) ab; //downcasting possible
		c.code();
	}
}