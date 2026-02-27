package oopInterface;

public class IITBombay extends Collages implements USEducationSystem, UKEducationSystem, IndianEducationSystem{
	
	final static double MINI_FEES = 90;

	//USEducationSystem
	@Override
	public void masterOfComputerEnggCourse() {
		System.out.println("IIT------masterOfComputerEnggCourse");
		
	}

	@Override
	public void masterOfDataEnggCourse() {
		System.out.println("IIT------masterOfDataEnggCourse");
		
	}

	//UKEducationSystem
	@Override
	public void medicalScienceCourse() {
		System.out.println("IIT------medicalScienceCourse");
		
	}

	@Override
	public void cyberSecurityCourse() {
		System.out.println("IIT------cyberSecurityCourse");
		
	}

	//IndianEducationSystem
	@Override
	public void farmacyCourse() {
		System.out.println("IIT------farmacyCourse");
		
	}

	@Override
	public void aggricultureCourse() {
		System.out.println("IIT------aggricultureCourse");
		
	}
	
	//Common method
	@Override
	public void sclorshipApply() {
		System.out.println("IIT------sclorshipApply");
		
	}

	//grand parent method
	@Override
	public void collageStaffCriteria() {
		System.out.println("IIT------collageStaffCriteria");
		
	}
	
	//Individual methods
	
	public void entcEnggCourse() {
		System.out.println("IIT------entcEnggCourse");
	}
	
	public void mbbcMediaclCourse() {
		System.out.println("IIT------mbbcMediaclCourse");
	}
	
	
	//Collages class Override method
	@Override
	public void sportCourses() {
		System.out.println("IITBombay.......sportCourses");
	}
	
	//indiviuavl static methode
	public static void feesCollect() {
		System.out.println("IITBombay...feesCollect");
	}
	
	
	// from collgaes classs and collages class implements from newCourses interface
//	@Override
//	public void machinlearning() {
//		System.out.println("IITBombay...machinlearning");
//		
//	}
	


}
