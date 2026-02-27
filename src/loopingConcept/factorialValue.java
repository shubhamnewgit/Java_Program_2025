package loopingConcept;

import java.util.Scanner;

public class factorialValue {

	public static void main(String[] args) {
	/*
	 * Write a program to find the factorial value of any number
	 * example = factorail of 5 is = 5*4*3*2*1=120
	 */
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a value..");
		
		int num = sc.nextInt();
		
		int fact = 1;
		
		for(int i=num; i>=1; i--) {
			fact = fact*i;
		}
		
		System.out.println(" factorial of "+ num +" is :" + fact);
	}

}
