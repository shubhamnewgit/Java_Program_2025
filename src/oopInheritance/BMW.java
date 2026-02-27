package oopInheritance;

public class BMW extends Car{
	
	int carSpeed = 200;
	
	
	@Override
	public void start() {
		System.out.println("BMW start...");
		
	}
	
	public void autoParking() {
		System.out.println("BMW autoparking...");
	}
	
	

}
