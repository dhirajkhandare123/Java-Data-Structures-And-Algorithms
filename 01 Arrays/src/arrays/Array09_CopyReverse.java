/*
 * 
 * write a program to copy array into reverse way
 * without using extra array
 * 
 */


package arrays;

public class Array09_CopyReverse {
	public static void main(String[] args) {
		int []arr = {1,2,3,4,5,6,7,8,9};
		int n = arr.length;
		
		// display array
		for(int x: arr) {
			System.out.print(x + " ");
		}
		
		System.out.println();
		
		// two pointer method
		
		int i=0;
		int j=n-1;
		
		while(i<j) {
			int temp = arr[i];
			arr[i] = arr[j];
			arr[j] = temp;
			
			i++;
			j--;
		}
		
		// display array
		for(int x: arr) {
			System.out.print(x + " ");
		}
		
		
	}
}
