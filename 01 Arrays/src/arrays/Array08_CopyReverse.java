/*
 * 
 * write a program to copy array into reverse way
 * 
 */

package arrays;

public class Array08_CopyReverse {
	public static void main(String[] args) {
		int []arr = {1,2,3,4,5,6,7,8,9};
		int n = arr.length;
		
		// display array
		for(int x: arr) {
			System.out.print(x + " ");
		}
		
		int []rev = new int[n];
		
		for(int i=0;i<n;i++) {
			rev[n-i-1] = arr[i];
		}
		
		System.out.println();
		
		// display reverse array
		for(int x: rev) {
			System.out.print(x + " ");
		}
	}
}
