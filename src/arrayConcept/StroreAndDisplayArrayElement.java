package arrayConcept;

import java.util.Arrays;
import java.util.Scanner;

public class StroreAndDisplayArrayElement {

	public static void main(String[] args) {
		/*
		 * Write a program to store elements in an array and print it
		 */
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the length of array..");
		int l = sc.nextInt();
		
		int a[] = new int[l];
		
		for(int i=0; i<l; i++) {
			System.out.printf("Element of a[%d]", i);
			a[i] = sc.nextInt();
		}
		
		System.out.println(Arrays.toString(a));
		
		//OR
//		for(int v : a) {
//			System.out.println(v);
//		}

	}

}
