package stringConcept;

import java.util.Arrays;

public class StringMethods {

	public static void main(String[] args) {

		
		String str = "this is my java code im in internal room";
		
		System.out.println(str.length());
		
		System.out.println("lowest index is =" +0 );
		System.out.println("highest index =" + (str.length()-1));
		
		//1 charAt
		System.out.println(str.charAt(0));
		System.out.println(str.charAt(8));
		
		//2 indexOf
		
		System.out.println(str.indexOf("c"));
		System.out.println(str.indexOf("java"));
		
		System.out.println(str.indexOf("i")); // 1st occurance  //2
		System.out.println(str.indexOf("i", str.indexOf("i")+1));  //5
		int secondOcc = str.indexOf("i", str.indexOf("i")+1);  // 2nd occ
		System.out.println(str.indexOf("i", str.indexOf("i")+secondOcc)); // 3rd occ //21
		System.out.println(str.indexOf("i", str.indexOf("i")+str.indexOf("i", str.indexOf("i")+secondOcc))); //24
		
		//3 toUpperCase
		
		String s1 = "automation by java";
		System.out.println(s1.toUpperCase()); //AUTOMATION BY JAVA
		
		//4 toLowerCase
		String s2 = "SELENIUM BY PYTHON";
		System.out.println(s2.toLowerCase());
		
		//5 trim
		String s3 = "  shubham is good man  ";
		System.out.println(s3.trim());
		
		
		//6 replace
		
		String dob = "01-01-2020";
		System.out.println(dob.replace("-", "/"));
		
		//7 replaceAll
		
		String loop = "i love testing";
		
		System.out.println(loop.replaceAll("love", "enjoy"));
		System.out.println("shubham".replace("s", "b"));
		
		//8 contains
		
		String msg = "welcome home";
		System.out.println(msg.contains("home"));
		System.out.println(msg.contains("alon"));
		
		//9 equals
		
		String t1 = "hello selenium";
		String t2 = "hello Selenium";
		
		System.out.println(t1.equals(t2));
		System.out.println(t1.equalsIgnoreCase(t2));
		
		//10 split
		
		String lang = "java_python_rubbey_javascript";
		
		String lg[] = lang.split("_");
		System.out.println(Arrays.toString(lg));
		
		String data = "xXtestingXxXseleniumXXxXautomationxXxjavaX";
		
		String dg[] = data.split("xX");
		
		System.out.println(dg[0]);
		System.out.println(Arrays.toString(dg));
		
		String dta = "testing | automation | java | python";
		String a[] = dta.split("\\|"); 
		System.out.println(a[0]);
		System.out.println(Arrays.toString(a));
		
		
		//
		String word = "i \"love\" sleep";
		System.out.println(word); //i "love" sleep
		
		
		
		
	
		


	}

}
