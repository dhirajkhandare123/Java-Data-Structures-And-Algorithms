package arrays;

import java.util.Scanner;

public class Array05_FindElementInArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int []arr = {18, 3, 41, 66, 49, 13, 10};
		
		System.out.println("Enter element: ");
		int x = sc.nextInt();
		
		boolean flag = false;
		int idx = -1;
		
		for(int i=0; i<arr.length; i++) {
			if(arr[i] == x) {
				flag = true;
				idx=i;
				break;
			}
		}
		
		if(flag) {
			System.out.println("Found at index: " + idx);
		}
		else {
			System.out.println("Not found");
		}
		
		sc.close();
	}
}
