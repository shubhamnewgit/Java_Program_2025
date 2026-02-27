package stringConcept;

public class IsEmptyAndIsBlankString {

	public static void main(String[] args) {
		
		String str = ""; // empty and blank sting
		System.out.println("---------\"\"------");
		System.out.println("is blank string : " + str.isBlank()); //true
		System.out.println("is Empty string : " + str.isEmpty());  //true
		
		
		String st = " "; // blank but not empty
		System.out.println("---------\" \"------");
		System.out.println("is blank string : " + st.isBlank()); //true
		System.out.println("is Empty string : " + st.isEmpty());  //false
		
		
		String st1 = " s "; // not blank, not empty
		System.out.println("---------\" \"------");
		System.out.println("is blank string : " + st1.isBlank()); //false
		System.out.println("is Empty string : " + st1.isEmpty());  //false
		

	}

}
