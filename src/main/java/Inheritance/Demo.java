//Inheritance is an OOP features in which a class(subclass or child )derives from another class
package Inheritance;

public class Demo {

	public Demo() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int res = 0;

	        Demo2 res1 = new Demo2();

	        res = res1.a;

	        System.out.println("Value of a: " + res);

	        res1.display();
	        res1.fun();

	        int res2 = 0;

	        res2 = res1.b;

	        System.out.println("Value of b: " + res2);
	}

}

class Demo1{
	int a=10;
	int b=30;
	void display() {
		System.out.println("Inside Display"+a+""+""+b);
	}
	void fun() {
		System.out.println("Inside fum");
	}
}
class Demo2 extends Demo1{

	public static Demo2 res1;
	
}