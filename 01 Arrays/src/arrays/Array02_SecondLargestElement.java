package arrays;

import java.util.Scanner;

public class Array02_SecondLargestElement {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter size: ");
		int n = sc.nextInt();
		
		int []arr = new int[n];
		
		System.out.println("Enter element: ");
		
		for(int i=0;i<n;i++) {
			System.out.println("Enter: ");
			arr[i] = sc.nextInt();
		}
		
		for(int i=0;i<n;i++) {
			System.out.print(arr[i] + " | ");
			
		}
		
		System.out.println();
		
		int firstMax = Integer.MIN_VALUE;
		int secondMax = Integer.MIN_VALUE;
		
		for(int i=0;i<n;i++) {
			if(arr[i] > firstMax) {
				secondMax = firstMax;
				firstMax = arr[i];
			}
			else if(arr[i] > secondMax) {
				secondMax = arr[i];
			}
		}
		
		System.out.println("First Largest: " + firstMax);
		
		System.out.println("Second Largest: " + secondMax);
		
		sc.close();
	}
}
