package superAndthisKeywords;

public class BMW extends Car{
	
	int speed = 200;
	
	public BMW() {
		this(20,40);
		System.out.println("BMW Default constructor..");
		this.price(); // method calling inside the constructor
	}
	
	public BMW(int a, int b) {
		super(30);
		System.out.println("BMW two para constructor.." + a);
	}
	
	@Override
	public void display() {
		super.display(); //calling super class display method
		System.out.println("BMW---display");
		System.out.println(speed);
		int carSpeed = super.speed; // calling super calss speed var
		System.out.println(carSpeed);
		billing();
		//or
		//this.billing();
	}
	
	@Override
	public void price() {
		System.out.println("BMW price.....");
	}
	
	public void billing() {
		System.out.println("BMW billing....");
		super.price();
		
	}

}
