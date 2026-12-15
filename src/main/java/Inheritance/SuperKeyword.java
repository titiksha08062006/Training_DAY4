// The super keyword refers to the immediate parent 
//Parent class portion of the current object .It is commonly
// used to access a parent .It is commonly used to access a parent-class field
//or method hidden/overridden in the child class and to invoke a parent constructor

package Inheritance;

public class SuperKeyword {

    public static void main(String[] args) {

        SuperDerived obj = new SuperDerived(10, 20, 30, 40);

        obj.display();
    }
}

class SuperBase {

    SuperBase() {
        System.out.println("Inside Base Default Constructor");
    }

    SuperBase(int x, int y) {
        System.out.println("Inside Base Parameterized Constructor");
    }

    void Display() {
        System.out.println("Inside Display");
    }
}

class SuperDerived extends SuperBase {

    SuperDerived() {
        System.out.println("Inside Derived Default Constructor!");
    }

    SuperDerived(int x, int y, int a, int b) {

        super(a, b);

        System.out.println("Inside Derived Parameter Constructor");
    }

    void display() {

        super.Display();

        System.out.println("Inside Derived Display");
    }
}