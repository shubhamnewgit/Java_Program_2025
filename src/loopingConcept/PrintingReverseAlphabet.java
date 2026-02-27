package loopingConcept;

import java.util.Scanner;

public class PrintingReverseAlphabet {

	public static void main(String[] args) {
		
		char s;
		for(s='z'; s>='a'; s--) {
			System.out.println(s);
		}
		
		System.out.println("------------************--------------");
		
		//OR
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter ASCCI value of z..");
		int v1 = sc.nextInt();
		System.out.println("enter the ASCCI value of a..");
		int v2 = sc.nextInt();
		
		while(v1>=v2) {
			System.out.println((char)v1);
			v1--;
		}

	}

}
