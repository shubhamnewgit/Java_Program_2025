package loopingConcept;

import java.util.Scanner;

public class ACSIIValue {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the alphabet..");
		char ch= sc.next().charAt(0);
	
	if(ch=='z') {
		for(char al='a'; al<='z'; al++) {
			System.out.println((int)al);
		  }
		}
		else if(ch=='Z'){
			for(char al='A'; al<='Z'; al++) {
				System.out.println((int)al);
			}
		}
		else {
			System.out.println("please pass correct last alphabet..");
		}
		
	

	}

}
