package oopInheritance;

public class Audi extends Car{
	
	
	public void theSafty() {
		System.out.println("Audi Safty...");
	}
	
	@Override
	public void start() {
		System.out.println("Audi start..");
	}
	
	@Override
	public void engin() {
		System.out.println("Audi engin...");
	}

}
