package arrayConcept;

import java.util.Arrays;

public class SortingArrayAsendingOrder {

	public static void main(String[] args) {
		
		int arr[] = new int [10];
		arr[0] = 23;
		arr[1] = 1;
		arr[2] = 9;
		arr[3] = 2;
		arr[4] = 8;
		arr[5] = 31;
		arr[6] = 6;
		arr[7] = 3;
		arr[8] = 5;
		arr[9] = 7;
		System.out.println("orignal array : "+ Arrays.toString(arr));
		Arrays.sort(arr);
		
		System.out.println("sorting array : " + Arrays.toString(arr) );
				

	}

}
