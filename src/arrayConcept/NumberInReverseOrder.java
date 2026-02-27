package arrayConcept;

import java.util.Arrays;
import java.util.Scanner;

public class NumberInReverseOrder {

	public static void main(String[] args) {
		/*
		 * Write a program to read n number of values in an array and display in reverse order
		 */
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the limit of array...");
		int l = sc.nextInt();
		int a[] = new int[l];
		for(int i=0; i<l; i++) {
			System.out.printf("Element of a[%d]", i);
			a[i] = sc.nextInt();
		}
		
		for(int i=l-1; i>=0; i--) {
			System.out.println(a[i]);
		}

	}

}
