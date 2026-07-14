interface Payment {

    // Interface variable
    int MAX_LIMIT = 50000;  //public static final 

    // Abstract method
    void pay(double amount);

    // Static method (Java 8+)
    static void showLimit() {
        System.out.println("Maximum payment limit: " + MAX_LIMIT);
    }
}


class UPI implements Payment {

    @Override
	public void pay(double amount) {
        System.out.println("Paid using UPI: " + amount);
    }
	
	/*
	public void myMethod()
	{
		//MAX_LIMIT = 20000;  //error because public static final 
	}
	*/
}


class CreditCard implements Payment {

    public void pay(double amount) {
        System.out.println("Paid using Credit Card: " + amount);
    }
}


public class InterfaceDemo2 {

    public static void main(String[] args) {

        Payment p = new UPI();
        p.pay(2000);

        Payment p2 = new CreditCard();
        p2.pay(5000);

        // Calling interface static method
        Payment.showLimit();

        // Accessing interface variable
        System.out.println(Payment.MAX_LIMIT);
    }
}