package loopingConcept;

import java.util.Scanner;

public class PowerOfNumber {

	public static void main(String[] args) {
		/*
		 * Write a program to find the factorial value of any number
		 */
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter the base number..");
		int base = sc.nextInt();
		
		System.out.println("enter the power number..");
		int pow = sc.nextInt();
		
		int result =1;
		
		for(int i=1; i<=pow; i++) {
			result =result*base;
		}
		
		System.out.println("Result :" + result);

	}

}
