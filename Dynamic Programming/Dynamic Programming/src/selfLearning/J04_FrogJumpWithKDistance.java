package selfLearning;

public class J04_FrogJumpWithKDistance {
    public static void main(String[] args) {

        int[] heights = {10, 30, 40, 50, 20};
        int k = 3;

        System.out.println(frogJump(heights, k)); // 30

    }

    static int frogJump(int[] arr, int k){
        int n = arr.length;
        int []dp = new int[n+1];
        dp[0] = 0;

        for(int i=0;i<=n-1;i++){
            int minEnergy = Integer.MAX_VALUE;
            for(int j=1;j<=k;j++){
                if(i-j>=0){
                    int energy = dp[i-j] + Math.abs(arr[i] - arr[i-j]);
                    minEnergy = Math.min(minEnergy, minEnergy);
                }

                dp[i] = minEnergy;
            }
        }

        return dp[n-1];
    }
}

/*

This problem is an extension of the previous Frog Jump problem.

Previously, the frog could jump only 1 or 2 steps. Now, it can jump up to K steps.
1. Problem statement
You are given an array heights[] of size n, where each element represents the height of a stone.

A frog starts at stone 0 and wants to reach stone n-1.

The frog can jump from its current stone to any of the next K stones.

The energy used for a jump from stone i to stone j is:
\[
|heights[i]-heights[j]|
\]

Find the minimum total energy required to reach the last stone.

Example:
n = 5;
k = 3;

heights = {10, 30, 40, 50, 20};


Output:
30

 */
