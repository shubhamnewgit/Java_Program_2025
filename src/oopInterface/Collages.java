package oopInterface;

public class Collages implements NewCources {
	
	public void sportCourses() {
		System.out.println("Collages.......sportCourses");
	}
	
	public void armyCourses() {
		System.out.println("Collages......armyCourses");
	}

	// method from NewCources
	@Override
	public void machinlearning() {
		System.out.println("Collages...machinlearning");
		
	}

}
