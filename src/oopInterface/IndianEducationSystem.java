package oopInterface;

public interface IndianEducationSystem extends WolrdEducationSystem {
	
	double MINI_FEES = 70;
	
	public void farmacyCourse();
	
	public void aggricultureCourse();
	
	public void sclorshipApply();
	
	public static void feesCollect() {
		System.out.println("IndianEducationSystem...feesCollect");
	}
	

}
