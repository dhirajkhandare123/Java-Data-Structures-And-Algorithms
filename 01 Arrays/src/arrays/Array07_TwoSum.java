/*
 * find doublet of array whose sum is equal to target
 * 
 * Leetcode (two sum)
 */


package arrays;

public class Array07_TwoSum {
	public static void main(String[] args) {
		int []arr = {1,3,2,4,3,4,1,6};
		
		int n = arr.length;
		
		int target = 7;
		
		for(int i=0;i<=n-2;i++) {
			for(int j=i+1;j<=n-1;j++) {
				if(arr[i] + arr[j] == target) {
					System.out.println(i + ", " + j);
				}
			}
		}
		
	}
}
