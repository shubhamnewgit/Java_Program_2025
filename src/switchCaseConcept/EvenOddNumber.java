package switchCaseConcept;

public class EvenOddNumber {

	public static void main(String[] args) {
		
		
		//Write a program to Check whether the number is even or odd using switch statement
		
				int numb = 1;
				
				switch (numb%2) {
				case 0:
					System.out.println(numb +" is the even number...");
					break;
				case 1:
					System.out.println(numb +" is the odd number...");
					break;

				default:
					System.out.println("incorrect number..."+numb);
					break;
				}
				

	}

}
