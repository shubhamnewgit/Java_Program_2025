package loopingConcept;

import java.util.Scanner;

public class ReverseTable {

	public static void main(String[] args) {
	
		/*
		 * Write a program to print reverse tables
		 */
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter starting value...");
		int s = sc.nextInt();
		System.out.println("Enter the ending value...");
		int e = sc.nextInt();
		System.out.println("Enter the table value...");
		int t = sc.nextInt();
		
		while(e>=s) {
			System.out.println(t+"*"+e +"=" +(t*e));
			e--;
		}

	}

}
