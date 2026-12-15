package Inheritance;

public class Employee {
	   int id;
	   String name;
	   double basicSalary;    
	   
	public Employee(int id,String name,double salary) {
		// TODO Auto-generated constructor stub
		this.id=id; this.name=name; basicSalary=salary;    }    double calculateSalary() { return basicSalary; }    double calculateSalary(double bonus) { return basicSalary+bonus; } 

		   void display() {       
			   System.out.println(id+" "+name+" Basic: "+basicSalary);
		   }
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Employee e=new Employee(101,"Nel",30000);       
		 e.display();     
		 System.out.println(e.calculateSalary());  
		 System.out.println(e.calculateSalary(5000));
	}

}
