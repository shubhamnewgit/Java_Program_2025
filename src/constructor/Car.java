package constructor;

public class Car {
	
	String name;
	double price;
	String colour;
	String licenNumber;
	String brand;
	
	
	public Car(String name, double price, String brand) {
		this.name = name;
		this.price = price;
		this.brand = brand;
	}
	
	
	public Car(String name, String brand) {
		this.name = name;
		this.brand = brand;
	}

	
	public Car(String name, double price, String licenNumber, String brand) {
		this.name = name;
		this.price = price;
		this.licenNumber = licenNumber;
		this.brand = brand;
	}

	
	public Car(String name, double price, String colour, String licenNumber, String brand) {
		this.name = name;
		this.price = price;
		this.colour = colour;
		this.licenNumber = licenNumber;
		this.brand = brand;
	}
	
	
	
	
	

}
