package striverplaylist;

public class Arr03_ArraySortedOrNot {
	public static void main(String[] args) {
		int []arr = {22, 31, 47, 55, 59, 67, 67};
		
		int []v = {22, 31, 47, 55, 55, 59, 62, 54, 67, 67};
		
		if(isSorted(v)) {
			System.out.println("Sorted");
		}
		else {
			System.out.println("Not sorted");
		}
		
	}
	
	static boolean isSorted(int []arr) {
		
		for(int i=1;i<=arr.length-1;i++) {
			if(arr[i] < arr[i-1]) {
				return false;
			}
		}
		return true;
	}
}
