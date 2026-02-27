package oopInterface;

public class TestCollage {

	public static void main(String[] args) {
		
		IITBombay clg = new IITBombay();
		
		clg.masterOfComputerEnggCourse();
		clg.masterOfDataEnggCourse();
		clg.medicalScienceCourse();
		clg.cyberSecurityCourse();
		clg.aggricultureCourse();
		clg.farmacyCourse();
		clg.sclorshipApply();
		clg.collageStaffCriteria();
		clg.entcEnggCourse();
		clg.mbbcMediaclCourse();
		clg.sportCourses();
		clg.machinlearning();
		
		System.out.println(IITBombay.MINI_FEES);
		System.out.println(USEducationSystem.MINI_FEES);
		System.out.println(UKEducationSystem.MINI_FEES);
		System.out.println(IndianEducationSystem.MINI_FEES);
		
		IndianEducationSystem.feesCollect();
		IITBombay.feesCollect();
		
		
		//parent interface ref hold class property
		// we can access only IndianEducationSystem interface method and common methods
		System.out.println("----IndianEducationSystem ind = new IITBombay()---");
		IndianEducationSystem ind = new IITBombay();
		ind.aggricultureCourse();
		ind.farmacyCourse();
		ind.sclorshipApply();
		
		System.out.println("---Collages cr = new IITBombay()---");
		//by using collages ref ver we can call only thos method which is available in Collages class
		Collages cr = new IITBombay();
		cr.armyCourses();
		cr.machinlearning();
		cr.sportCourses();
		
		

	}

}
