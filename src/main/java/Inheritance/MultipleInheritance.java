
package Inheritance;

public class MultipleInheritance {

    public static void main(String[] args) {

        Child obj = new Child();

        obj.display();
        obj.show();
        obj.details();
    }
}

interface Father {

    void display();
}

interface Mother {

    void show();
}

class Child implements Father, Mother {

    public void display() {
        System.out.println("This is Father method");
    }

    public void show() {
        System.out.println("This is Mother method");
    }

    void details() {
        System.out.println("This is Child class");
    }
}
