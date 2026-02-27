package constructor;

public class TestClass {

	public static void main(String[] args) {
		
		Car c1 = new Car("X1", "BMW");
		System.out.println(c1.name + " " + c1.brand);
		
		Car c2 = new Car("harrier", 32.00, "Tata");
		System.out.println(c2.name + " " + c2.price + " " + c2.brand);
		
		Car c3 = new Car("ODI", 54, "786554", "Odir1");
		System.out.println(c3.name + " " + c3.price + " " + c3.licenNumber + " " + c3.brand);
		
		Car c4 =new Car("XUV700", 34, "Black", "987uy76", "Mahindra");
		System.out.println(c4.name + " " + c4.price + " " + c4.colour + " " + c4.licenNumber + " " + c4.brand);

	}

}
