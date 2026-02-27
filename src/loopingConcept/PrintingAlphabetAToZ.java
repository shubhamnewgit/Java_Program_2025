package loopingConcept;

import java.util.Scanner;

public class PrintingAlphabetAToZ {

	public static void main(String[] args) {
		/*
		 * Write a program to print all alphabets from a to z
		 */
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the ASCCI value of 'a'");
		int v1 = sc.nextInt();
		System.out.println("Enter the ASCCI value of 'z'");
		int v2 = sc.nextInt();
		
		while(v1<=v2) {
			System.out.println((char)v1);
			v1++;
		}
		
		//OR
		System.out.println("-----------***********--------------");
		char s;
		for(s='a'; s<='z'; s++) {
			System.out.println(s);
		}

	}

}
