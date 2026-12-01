package arrays;

public class Array03_ReverseArray {
	public static void main(String[] args) {
		System.out.println("Reverse Array: ");
		
		int []arr = {1, 21, 13, 45, 32, 10, 7};
		
		int n = arr.length;
		
		int []rev = new int[n];
		
		for(int i=0;i<n;i++) {
			rev[i] = arr[n-i-1];
		}
		
		System.out.println("Array: ");
		
		for(int i : arr) {
			System.out.print(" " + arr[i]);
		}
		
		System.out.println("Reverse Array: ");
		
		for(int i : rev) {
			System.out.print(" " + rev[i]);
		}
	}
}
