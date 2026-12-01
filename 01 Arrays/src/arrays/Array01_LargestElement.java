package arrays;

import java.util.Scanner;

public class Array01_LargestElement {
	public static void main(String []args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter size: ");
		int n = sc.nextInt();
		
		int []arr = new int[n];
		
		System.out.println("Enter array elements: ");
		
		for(int i=0;i<n;i++) {
			System.out.println("Enter: ");
			arr[i] = sc.nextInt();
		}
		
		for(int i=0;i<n;i++) {
			System.out.print(arr[i] + " ");
		}
		
		System.out.println();
		
		// find largest element
		
		int maxElement = Integer.MIN_VALUE;
		int maxIdx = -1;
		
		for(int i=0;i<n;i++) {
			if(arr[i] > maxElement) {
				maxElement = arr[i];
				maxIdx = i;
			}
		}
		
		System.out.println("Largest: " + maxElement);
		System.out.println("Index: " + maxIdx);
		
		sc.close();
		
	}
}
