package striverplaylist;

public class Arr01_LargestElement {
	public static void main(String[] args) {
		int [] arr = {3, 2, 1, 3,2};
		
		System.out.println("Maximum Element: " + maxElement(arr));
	}
	
	static int maxElement(int []arr) {
		int maxEle = Integer.MIN_VALUE;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i] > maxEle) {
				maxEle = arr[i];
			}
		}
		return maxEle;
	}
}
