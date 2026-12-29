/*
 * Given an array of integers cost[] where cost[i] is the cost of the ith step on a staircase. 
 * Once the cost is paid, you can either climb one or two steps. Return the minimum cost to reach 
 * the top of the floor.
Assume 0-based Indexing. You can either start from the step with index 0, or the step with index 1.

Input: cost[] = [10, 15, 20]
Output: 15
Explanation: Cheapest option is to start at cost[1], pay that cost, and go to the top.

Input: cost[] = [1, 100, 1, 1, 1, 100, 1, 1, 100, 1]
Output: 6
Explanation: Cheapest option is to start on cost[0], and only step on 1s, skipping cost[3].

 */

package gfg.video01;

import java.util.Arrays;

public class MinimumClimbingStairs {
	
	static int []dp;
	
	static int minimumClimbingStairs(int []cost) {
		int n = cost.length;
		dp = new int[n];      // 0 to n-1
		Arrays.fill(dp, -1);  // mark
		return Math.min(minCost(0, cost), minCost(1, cost));
	}
	
	static int minCost(int i, int[]cost) {
		if(i>=cost.length) return 0;
		if(dp[i]!=-1) return dp[i];
		int ans = cost[i] + Math.min(minCost(i+1, cost), minCost(i+2, cost));
		dp[i] = ans;
		return ans;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	}

}
