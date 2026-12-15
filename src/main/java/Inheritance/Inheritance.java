package Inheritance;

public class Inheritance {

	public Inheritance() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Derived obj = new Derived();

	        obj.fun();

	        int res = obj.num1;

	        System.out.println("Value of num1 = " + res);

	        obj.display();
	        obj.display2();
	        obj.fun2();
	}

}
class Base{
	int num1=10;
	protected int num2 =20;
	void display() {
		System.out.println("Inside display!");
	}
	void fun() {
		System.out.println("Inside fun=");
	}
}
class Derived extends Base {
	 int num1=10;
	 int num2=20;
	 void display2() {
			System.out.println("Inside display="+num2);
		}
		void fun2() {
			System.out.println("Inside fun="+num1);
		}
}