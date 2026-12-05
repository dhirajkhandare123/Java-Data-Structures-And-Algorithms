package striverplaylist;

public class Arr02_SecondLArgest {
	public static void main(String[] args) {
		int [] arr = {31, 62, 81, 83,72};
		
		System.out.println("Maximum Element: " + maxElement(arr));
	}
	
	static int maxElement(int []arr) {
		int maxEle = arr[0];
		int secondMax = Integer.MIN_VALUE;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i] > maxEle) {
				secondMax = maxEle;
				maxEle = arr[i];
			}
			else if(arr[i] > secondMax) {
				secondMax = arr[i];
			}
		}
		return secondMax;
	}
}
