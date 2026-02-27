package switchCaseConcept;

public class VowelOrConsonant {

	public static void main(String[] args) {
		
		//Write a program to Check whether a character is a vowel or consonant using switch statement
		
				char val='A';
				
				switch (val) {
				case 'a':
				case 'A':
					System.out.println(val + " is the vowel..");
					break;
					
				case 'e':
				case 'E':
					System.out.println(val + " is the vowel..");
					break;
					
				case 'i':
				case 'I':
					System.out.println(val + " is the vowel..");
					break;
					
				case 'o':
				case 'O':
					System.out.println(val + " is the vowel..");
					break;
					
				case 'u':
				case 'U':
					System.out.println(val + " is the vowel..");
					break;

				default:
					System.out.println(val + " is the consonant..");
					break;
				}

	}

}
