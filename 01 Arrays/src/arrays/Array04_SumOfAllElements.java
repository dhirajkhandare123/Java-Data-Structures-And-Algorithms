
/*
 * Calculate the sum of all array elements
 */
package arrays;

public class Array04_SumOfAllElements {
	public static void main(String[] args) {
		int []arr = {18, 3, 41, 66, 49, 13, 10};
		int n = arr.length;
		
		int sum=0;
		
		for(int i=0;i<=n-1;i++) {
//			System.out.println(sum + " + " + arr[i]);
			sum += arr[i];
			
		}
		
		System.out.println("Sum: " + sum);
	}
}
