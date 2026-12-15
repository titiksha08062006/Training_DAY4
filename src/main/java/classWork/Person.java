
package classWork;

public class Person {

    String name;
    int age;

    void details() {
        System.out.println("Student name: " + name);
        System.out.println("Student Age: " + age);
    }

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public static void main(String[] args) {

        Student s = new Student("Riya", 20, 101);

        s.details();
        s.studentDetails();
    }
}

class Student extends Person {

    int rollNo;

    public Student(String name, int age, int rollNo) {

        super(name, age);

        this.rollNo = rollNo;
    }

    void studentDetails() {
        System.out.println("Roll Number: " + rollNo);
    }
}
