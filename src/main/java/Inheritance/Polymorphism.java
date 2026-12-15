package Inheritance;

public class Polymorphism {

	public Polymorphism() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  payment payment  = new CardPayment();
	        payment.pay(1500);

	}

}
class payment{
	void pay(double amount) {
		System.out.println("Generic payment:"+amount);
	}
}
class CardPayment extends payment{
	void pay(double amount) {
		System.out.println("Paid by Card :"+amount);
	}
}
class UpiPayment extends payment{
	void payment(double amount) {
	System.out.println("Paid by UPI:"+amount);
	}
}
