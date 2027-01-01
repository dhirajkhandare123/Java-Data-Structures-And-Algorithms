package striver;

import java.util.Arrays;

public class DP03_FrogJump {

    static int []dp;

    static void main(String[] args) {
        int []height = {30, 10, 60, 10, 60, 50};
        int n = height.length;
        // Pass n - 1 (index 5), not n (6)
        System.out.println("Minimum Energy: " + frogJump(n-1, height));


        // Memoization
        dp = new int[n+1];
        Arrays.fill(dp, -1);
        System.out.println("Minimum Energy (Memoization): " + frogJump2(n-1, height));

    }

    static int frogJump(int n, int []height){

        // Base case: 0 energy needed to stay at the first stair
        if (n == 0) return 0;

        int left = frogJump(n-1, height) + Math.abs(height[n] - height[n-1]);
        int right = Integer.MAX_VALUE;
        if(n>1){
            right = frogJump(n-2, height) + Math.abs(height[n] - height[n-2]);

        }

        int step = Math.min(left, right);

        return step;
    }

    // using memoization

    static int frogJump2(int n, int []height){
        if(n==0) return 0;
        if(dp[n]!=-1) return dp[n];

        int left = frogJump2(n-1, height) + Math.abs(height[n] - height[n-1]);


        int right = Integer.MAX_VALUE;
        if(n>1){
            right = frogJump2(n-2, height) + Math.abs(height[n] - height[n-2]);

        }

        return dp[n] = Math.min(left, right);
    }
}
