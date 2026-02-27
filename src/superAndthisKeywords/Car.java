package superAndthisKeywords;

public class Car {
	
	int speed = 100;
	
	public Car() {
		System.out.println("Car Default constructor..");
	}
	
	public Car(int a) {
		this();
		System.out.println("Car one para constructor.." + a);
	}
	
	
	public void display() {
		System.out.println("Car---display");
	}
	
	
	public void price() {
		System.out.println("Car price.....");
	}

}
