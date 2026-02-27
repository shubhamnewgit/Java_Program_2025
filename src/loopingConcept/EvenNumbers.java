package loopingConcept;

import java.util.Scanner;

public class EvenNumbers {

	public static void main(String[] args) {
		
		/*
		 * Write a program to print all even numbers between 1 to 100
		 */
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number of limit...");
		int l = sc.nextInt();
		
		for(int i=1; i<=l; i++) {
			if(i%2==0) {
				System.out.println(i);
			}
		}

	}

}
