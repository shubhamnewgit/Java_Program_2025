package arrayConcept;

import java.util.Scanner;

public class MaxAndMinNumber {

	public static void main(String[] args) {
	/*
	 * Write a program to find the maximum and minimum element in an array
	 */
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the limit of array..");
		int l = sc.nextInt();
		int a[] = new int[l];
		
		for(int i=0; i<l;i++) {
			System.out.printf("Element of a[%d]",i);
			a[i] = sc.nextInt();
		}
		
		int max = a[0];
		int min = a[0];
		
		for(int i=0; i<l; i++) {
			if(max<a[i]) {
				max=a[i];
			}
			if(min>a[i]) {
				min=a[i];
			}
				
		}
		
		System.out.println("Maximum element of arra : " + max);
		System.out.println("Minimun element of array : " + min);
	}

}
