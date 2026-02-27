package switchCaseConcept;

public class PrintWeekdayByUsingNumber {

	public static void main(String[] args) {
		
		//Write a program to read a weekday number and print weekday name using switch statement
		
				int num = 5;
				
				switch (num) {
				case 0:
					System.out.println("monday");
					break;
					
				case 1:
					System.out.println("tuesday");
					break;
					
				case 2:
					System.out.println("wednesday");
					break;
					
				case 3:
					System.out.println("thursday");
					break;
					
				case 4:
					System.out.println("friday");
					break;
					
				case 5:
					System.out.println("saturday");
					break;
					
				case 6:
					System.out.println("sunday");
					break;

				default:
					System.out.println("please pass correct number in between 0 to 6..." + num);
					break;
				}
				

	}

}
