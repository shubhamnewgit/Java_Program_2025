package oopInheritance;

public class Car extends Vehical{
	
	int carSpeed = 100;
	
	public void start() {
		System.out.println("car start...");
	}
	
	public void stop(){
		System.out.println("Car stop....");
	}
	
	public void refule() {
		System.out.println("car refule..");
	}
	
	
	@Override
	public void billing() {
		System.out.println("car billing...");
	}

}
