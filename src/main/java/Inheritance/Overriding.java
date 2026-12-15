package Inheritance;

public class Overriding {

	public Overriding() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     DerivedOne obj =new DerivedOne();
     obj.display();
     BaseOne obj1 = new BaseOne();
     obj1.display();
	}

}
class BaseOne{
	void display() {
		System.out.println("Inside Base Display");
	}
}
class DerivedOne extends BaseOne{
	void display() {
		System.out.println("Inside Derived Display");
	}
}
