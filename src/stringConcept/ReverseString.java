package stringConcept;

public class ReverseString {
	
	public static String reverseString(String s) {
		
		if(s == null) {
			return null;
		}
		
		if(s.isBlank() || s.isEmpty()) {
			return s;
		}
		
		int len = s.length();
		if(len==1) {
			return s;
		}
		

		String revString = "";
		for(int i = s.length()-1; i>=0; i--) {
			revString = revString + s.charAt(i);
		}
		
		return revString;
		
	}

	public static void main(String[] args) {
			
		System.out.println(reverseString("t"));
		System.out.println(reverseString(" "));
		System.out.println(reverseString("shubham"));
		System.out.println(reverseString("Automation Testing"));
		System.out.println(reverseString(null));
		System.out.println(reverseString("123"));
	}

}
