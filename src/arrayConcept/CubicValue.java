package arrayConcept;

import java.util.Scanner;

public class CubicValue {

	public static void main(String[] args) {
		/*
		 * Write a program to array elements to print cubic values
		 */
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the limit of array");
		int l = sc.nextInt();
		int a[]= new int[l];
		
		for(int i=0; i<l; i++) {
			System.out.printf("Element of a[%d]", i);
			a[i] = sc.nextInt();
		}
		
		for(int val : a) {
			System.out.println(val*val*val);
		}
		

	}

}
