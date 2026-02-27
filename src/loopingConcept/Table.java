package loopingConcept;

import java.util.Scanner;

public class Table {

	public static void main(String[] args) {
		
		/*
		 * Write a program to print tables
		 */
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the starting number...");
		int s = sc.nextInt();
		System.out.println("Enter the ending number...");
		int e = sc.nextInt();
		System.out.println("Enter the table number...");
		int t = sc.nextInt();
		
		while(s<=e) {
			System.out.println(t+"*"+s +"=" +(s*t));
			s++;
		}

	}

}
