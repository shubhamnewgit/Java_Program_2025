package oopInheritance;

public class TestCar {

	public static void main(String[] args) {
		
		System.out.println("---------BMW bm = new BMW();----------");
		BMW bm = new BMW();
		bm.start(); //override from car
		bm.autoParking(); // individual
		bm.engin(); // Inherate from vehical
		bm.refule(); // inherate from car
		bm.billing(); //inherate from car
		bm.stop();  // inherate from car
		System.out.println(bm.carSpeed);
		
		
		System.out.println("---------Audi au = new Audi();----------");
		
		Audi au = new Audi();
		au.start(); //override
		au.theSafty(); //individual
		au.refule(); // inherate from car
		au.billing(); // inherate from car
		au.engin(); //Override
		au.stop(); //inherate from car
		
		
		
		System.out.println("--------Car c = new BMW();---------");
		
		Car c = new BMW();
		
		c.start(); // override method but bmw start method will execute
		c.refule();
		c.billing();
		c.stop();
		System.out.println(c.carSpeed);
		
		System.out.println("--------Car cr = new Car();------------");
		
		Car cr = new Car();
		 cr.start();
		 cr.refule();
		 cr.billing();
		 cr.stop();
		 System.out.println(cr.carSpeed);
		
		

	}

}
