package loopingConcept;

import java.util.Scanner;

public class PrintingAllNaturalNo {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter the first number");
		int s1 = sc.nextInt();
		System.out.println("enter the secodn number");
		int s2 = sc.nextInt();
		
		while(s1<=s2) {
			System.out.println(s1);
			s1++;
		}

	}

}
