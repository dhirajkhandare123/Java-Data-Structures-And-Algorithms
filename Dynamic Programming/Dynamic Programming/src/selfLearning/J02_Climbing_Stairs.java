package selfLearning;

public class J02_Climbing_Stairs {
    static void main(String[] args) {
        int n = 3;
        System.out.println(stairs(n));
    }

    static int stairs(int n){
        int []dp = new int[n+1];
        dp[0] = 0;
        dp[1] = 1;
        dp[2] = 2;
        for(int i=3; i<=n; i++){
            dp[i] = dp[i-1] + dp[i-2];
        }

        return dp[n];
    }
}

/*
You are climbing a staircase with n steps.

Each time, you can climb either:
- 1 step
- 2 steps
Return the total number of distinct ways to reach the top.
 */
