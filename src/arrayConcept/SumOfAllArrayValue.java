package arrayConcept;

import java.util.Scanner;

public class SumOfAllArrayValue {

	public static void main(String[] args) {
		/*
		 * Write a program to print sum values of an array

		 */
		
		int a[] = new int[10];
		int sum = 0;
		
		for(int i=0; i<10; i++) {
			Scanner sc = new Scanner(System.in);
			System.out.printf("Element of a[%d] :", i);
			a[i] = sc.nextInt();
		}
		
		for(int s : a) {
			sum += s;
		}
		System.out.println(sum);
		
	}

}
