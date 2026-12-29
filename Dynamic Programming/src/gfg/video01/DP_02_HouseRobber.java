package gfg.video01;

import java.util.Arrays;

public class DP_02_HouseRobber {
	static int []dp;
	
	static int findMaxSum(int []arr) {
		int n = arr.length;
		dp = new int[n];  // 0 to n-1
		Arrays.fill(dp, -1);  // mark
		return loot(0, arr);
		

	}
	
	static int loot(int i, int []arr) {
		if(i >= arr.length) return 0;
		if(dp[i]!=-1) return dp[i];
		
		int pick = arr[i] + loot(i+2, arr);
		int skip = loot(i+1, arr);
		
		int ans = Math.max(pick, skip);
		dp[i] = ans;
		
		return ans;
		

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int []arr = {1,2,3,1};
		
		System.out.println(findMaxSum(arr));
	}

}
