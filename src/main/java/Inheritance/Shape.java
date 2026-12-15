package Inheritance;

public class Shape {
 void describe() {
	  System.out.println("I am Shape!");
 }
	public Shape() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  Circle c = new Circle();
	        c.describe();
	        c.drawCircle();
	        Rectangle r = new Rectangle();
	        
	        r.drawRectangle();
      	}

}
class Circle extends Shape{
	void drawCircle(){
		System.out.println("I am a circle!");
	}
}
class Rectangle extends Shape{
	void drawRectangle(){
		System.out.println("I am a Rectangle!");
	}
}