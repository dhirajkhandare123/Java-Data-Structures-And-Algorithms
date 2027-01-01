package striver;

import java.util.Arrays;

// fibonacci number

public class DP01_Fibonacci {
    static int []dp;

    static void main(String[] args) {
        int n = 6;
        dp = new int[n+1];
        Arrays.fill(dp, -1);

        int memoization = fibo1(n);

        // tabulation
        dp[0] = 0;
        dp[1] = 1;
        int tabulation = fibo2(n);

        System.out.println(tabulation);

    }

    // memoization
    static int fibo1(int n){
        if(n==1 || n==2) return 1;
        if(dp[n]!=-1) return dp[n];

        int ans = fibo1(n-1) + fibo1(n-2);
        dp[n] = ans;
        return ans;
    }

    // tabulation
    static int fibo2(int n){

        for(int i=2;i<=n;i++){
            dp[i] = dp[i-1] + dp[i-2];
        }

        return dp[n];

    }
}
