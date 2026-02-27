package switchCaseConcept;

public class SelectGender {

	public static void main(String[] args) {
		
		//Write a program to read gender(M/F) and print the corresponding gender using a switch statement
		
				char gen = 'F';
				
				switch (gen) {
				case 'm':
				case 'M':
					System.out.println("Gender is Male");
					break;
					
				case 'f':
				case 'F':
					System.out.println("Gender is FMale");
					break;

				default:
					System.out.println("please enter correct gender..." + gen);
					break;
				}

	}

}
