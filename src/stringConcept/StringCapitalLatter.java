package stringConcept;

public class StringCapitalLatter {

	public static void main(String[] args) {
		
		String str = "this is my java code"; // "This Is my Java Code"
		
		//without using replace method
		String sr[] = str.split(" ");
		
		String newString = "";
		for(String s : sr) {
			for(int i=0; i<=s.length()-1; i++){
				if(i==0) {
					newString = newString+String.valueOf(s.charAt(i)).toUpperCase();
				}
				else {
					newString = newString+ s.charAt(i);
				}
				
			}
			newString=newString+" ";
		}
		System.out.println(newString.trim());
		
		//OR
		//with replace method
		String newStr="";
		for(String s1 : sr) {
			newStr=newStr+s1.replace(String.valueOf(s1.charAt(0)), String.valueOf(s1.charAt(0)).toUpperCase())+" ";	
		}
		System.out.println(newStr);
		
		
		
	}

}
