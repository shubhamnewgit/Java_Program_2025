package stringConcept;

public class ReverseStringWords {

	public static void main(String[] args) {
		
		String str = "this is my java code";
		
		String sr [] = str.split(" ");
		String rev = "";
		for(String s : sr) {
			int len = s.length();
			for(int i = len-1; i>=0; i--) {	
				if(i == 0) {
					s=s.toUpperCase();
				}
				rev = rev+s.charAt(i);
			}
			rev = rev + " ";
			
		}
		
		System.out.println(rev.trim());
	

	}

}
