package loopingConcept;

import java.util.Scanner;

public class PrintingNumbersInReverse {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter first number s1..");
		int s1 = sc.nextInt();
		System.out.println("Enter secodn number s2..");
		int s2= sc.nextInt();
		
		while(s1>=s2) {
			System.out.println(s1);
			if(s1==0) {
				break;
			}
			s1--;
		}
		
		if(s1<s2) {
			System.out.println("frist number is not greater that second, please enter correct numbers...");
		}
		
		
		

	}

}
