package loopingConcept;

import java.util.Scanner;

public class SumOfOddNum {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number...");
		int num = sc.nextInt();
		int counter=0;
		int sum = 0;
		
//		while(counter<=num) {
//			if(counter%2==1) {
//				sum=sum+counter;
//			}
//			counter++;
//		}
		
		
		//OR
		
		for(int i=1; i<=num; i++) {
			if(i%2==1) {
				sum = sum+i;
			}
		}
		
		System.out.println(sum);
	}

}
