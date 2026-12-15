package Inheritance;

public class MethodOverriding {

	public MethodOverriding() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
           Animal a1= new Dog();
           Animal a2=new Cat();
           a1.sound();
           a2.sound();
	}

}
class Animal{
	void sound() {
		System.out.println("Animal sounds");
	}
}
class Dog extends Animal{
	void sound() {
		System.out.println("Dog barks");
	}
}
class Cat extends Animal {
	void sound() {
		System.out.println("Cat Mewos");
	}
}
