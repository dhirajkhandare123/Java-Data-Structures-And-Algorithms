package selfLearning;

import java.util.Arrays;

public class J01_Fibonacci {
    static int[] dp;
    static void main(String[] args) {
        int n = 5;

        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1);

        System.out.println(fibo(n, dp));

        System.out.println(fibo2(n, dp));
    }

    static int fibo(int n, int []dp){
        if(n==0) return 0;
        if(n==1 || n == 2) return 1;
        if(dp[n]!=-1) return dp[n];
        int ans = fibo(n-1, dp) + fibo(n-2, dp);
        dp[n] = ans;
        return ans;

    }

    static int fibo2(int n, int []dp){
        dp[0] = 0;
        dp[1] = 1;

        for(int i=2; i<=n; i++){
            dp[i] = dp[i-1] + dp[i-2];
        }

        return dp[n];
    }




}
