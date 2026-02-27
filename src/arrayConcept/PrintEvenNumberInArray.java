package arrayConcept;

import java.util.Scanner;

public class PrintEvenNumberInArray {

	public static void main(String[] args) {
		/*
		 * Write a program to array elements print all even number
		 */
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the limit of array..");
		int l = sc.nextInt();
		int a[] = new int[l];
		
		for(int i=0; i<l; i++) {
			System.out.printf("Element of a[%d]", i);
			a[i]=sc.nextInt();
		}
		
		for(int num:a) {
			if(num%2==0) {
				System.out.println(num);
			}
		}

	}

}
