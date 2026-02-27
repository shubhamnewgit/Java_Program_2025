package loopingConcept;

import java.util.Scanner;

public class SumOfNaturalNum {

	public static void main(String[] args) {
		
		/*
		 *  Write a program to find sum of all natural numbers between 1 to n
		 */
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number...");
		int num = sc.nextInt();
		
		int sum = 0;
		
		for(int i=1; i<=num; i++) {
			sum = sum+i;
		}
		
		System.out.println(sum);

	}

}
