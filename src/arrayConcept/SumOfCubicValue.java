package arrayConcept;

import java.util.Scanner;

public class SumOfCubicValue {

	public static void main(String[] args) {
		/*
		 * Write a program to array elements to print sum of Cubic Values
		 */
		
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the limit of array...");
		int l = sc.nextInt();
		int a[]= new int[l];
		int sum=0;
		
		for(int i=0; i<l; i++) {
			System.out.printf("Element of a[%d]", i);
			a[i] = sc.nextInt();
		}
		
		for(int v:a) {
			sum = sum + (v*v*v);
		}
		
		System.out.println("Sum of cubic valus are : " + sum);

	}

}
