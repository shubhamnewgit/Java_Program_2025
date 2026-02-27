package stringConcept;

public class DataConvert {

	public static void main(String[] args) {
		
		String s = "100";
		System.out.println(s+20);
		//parseInt
		System.out.println(Integer.parseInt(s)+20);
		
		
		String t = "43.22";
		System.out.println(t+10);
		//parseFloat
		System.out.println(Float.parseFloat(t));
		
		String d = "55.55";
		//parsedouble
		System.out.println(Double.parseDouble(d)+10);
		
		String sh = "22";
		//parseshort
		System.out.println(Short.parseShort(sh)+20);
		System.out.println(Byte.MIN_VALUE);
		System.out.println(Byte.MAX_VALUE);
		
		String b = "true";
		//parseBoolean
		Boolean flag = Boolean.parseBoolean(b);
		if(flag==true) {
			System.out.println("true");
		}
		else {
			System.out.println("false");
		}
		
		//other to string convert
		int n=220;
		String val = String.valueOf(n);
		if(val.equals("220")) {
			System.out.println("String convert");
		}
		else {
			System.out.println("not convert to string");
		}

	}

}
