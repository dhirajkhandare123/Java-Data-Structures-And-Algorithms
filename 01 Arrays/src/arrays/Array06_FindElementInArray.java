package arrays;

import java.util.Scanner;

public class Array06_FindElementInArray {
	
	static int idx = -1;
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int []arr = {18, 3, 41, 66, 49, 13, 10};
		
		System.out.println("Enter element: ");
		int x = sc.nextInt();
		
		if(findElement(arr, x)) {
			System.out.println("Found at index: " + idx);
		}
		else {
			System.out.println("Not found");
		}
		
		sc.close();
	}
	
	static boolean findElement(int []arr, int x) {
		for(int i=0; i<arr.length; i++) {
			if(arr[i] == x) {
				
				idx=i;
				return true;
			}
		}
		
		return false;
		
	}
}
