package classWork;

public class Vehical {
     String brand;
     int speed;
	public Vehical( String brand, int speed) {
		// TODO Auto-generated constructor stub
		this .brand=brand;
		this.speed=speed;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
            cars car= new cars("TATA",300);
            car.display();
            bikes bike= new bikes("Honda",400);
            bike.display();
	}

}
class cars extends Vehical{

	 cars(String brand, int speed) {
		super(brand, speed);
		// TODO Auto-generated constructor stub
	}
	void display() {
		System.out.println("Brand of car:"+brand +" "+"Average Speed of Cars: "+speed+" per/hr");
	}
}
class bikes extends Vehical{

	 bikes(String brand, int speed) {
		super(brand, speed);
		// TODO Auto-generated constructor stub
		
	}
	 void display() {
			System.out.println("Brand of Bike:"+brand +" "+"Average Speed of bike: "+speed+" per/hr");
		}
}