package arrayConcept;

import java.util.Scanner;

public class SumOfEveneNumbers {

	public static void main(String[] args) {
		/*
		 * Write a program to array elements to print sum of even Numbers
		 */
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the limit of array...");
		int l = sc.nextInt();
		int a[]= new int[l];
		int sum = 0;
		
		for(int i=0; i<l; i++) {
			System.out.printf("Eelemt of a[%d]", i);
			a[i]=sc.nextInt();
		}
		
		for(int i=0; i<l; i++) {
			if(a[i]%2==0) {
				sum +=a[i];
			}
		}
		
		System.out.println("Sum of all even number is :" + sum);

	}

}
