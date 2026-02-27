package arrayConcept;

import java.util.Scanner;

public class AvarageValue {

	public static void main(String[] args) {
		/*
		 * Write a program to calculate the average value of array elements
		 */
				
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the array limit...");
		int l = sc.nextInt();
		int ar[] = new int[l];
		int sum = 0;
		
		for(int i=0; i<l; i++) {
			System.out.printf("Elemnt of a[%d]", i);
			ar[i] = sc.nextInt();
		}
		
		for(int i=0; i<l; i++) {
			sum += ar[i];
			
		}
		
		double avg = sum/l;
		System.out.println("sum of array value is : " + sum);
		System.out.println("Avg of array value is : " + avg);
		

	}

}
