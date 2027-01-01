package selfLearning;

public class J03_FrogJump {

    static void main(String[] args) {


            int[] heights = {10, 20, 30, 10};
            int n = heights.length;

            System.out.println(jumps(n-1, heights)); // 20

    }

    static int jumps(int n, int []arr){
        int []dp = new int[n+1];
        dp[0] = 0;

        for(int i=1;i<=n;i++){
            int oneStep = dp[i-1] + Math.abs(arr[i] - arr[i-1]);
            int twoSteps = Integer.MAX_VALUE;
            if(i>1){
                twoSteps = dp[i-2] + Math.abs(arr[i] - arr[i-2]);
            }
            dp[i] = Math.min(oneStep, twoSteps);
        }

        return dp[n];
    }
}

/*
This is a very important DP problem because it introduces minimum cost / minimum energy DP.
1. Problem statement
There are n stones arranged in a row. Each stone has a height given in an array heights[].

A frog starts at stone 0 and wants to reach stone n-1.

The frog can:
- Jump from the current stone to the next stone (1 step).
- Jump from the current stone to the stone after next (2 steps).
The energy used for a jump is the absolute difference between the heights of the starting and destination stones.

Find the minimum total energy required to reach the last stone.

Input:
n = 4
heights = [10, 20, 30, 10]

Output:
20
 */