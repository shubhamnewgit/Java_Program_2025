package switchCaseConcept;

public class SelectDays {

	public static void main(String[] args) {
		
		
String day = "tuesday";
		
		switch (day.trim().toLowerCase()) {
		case "monday":
			System.out.println("today is monday");
			break;
			
		case "tuesday":
			System.out.println("today is tuesday");
			break;
			
		case "wednesday":
			System.out.println("today is wednsday");
			break;
			
		case "thursday":
			System.out.println("today is thursday");
			break;
			
		case "friday":
			System.out.println("today is friday");
			break;
			
		case "saturday":
			System.out.println("today is saturday");
			break;
			
		case "sunday":
			System.out.println("today is sunday");
			break;

		default:
			System.out.println("please pass correct day..." + day);
			break;
		}
		
	}

}
