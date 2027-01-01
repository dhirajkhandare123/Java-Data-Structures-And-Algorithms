package striver;

//  problem (LeetCode 70) asks for the number of distinct ways to reach the top of an n-step
//  staircase when you can climb 1 or 2 steps at a time

import java.util.Arrays;

public class DP02_ClimbingStairs {
    static int []dp;

    static void main(String[] args) {
        int n = 3;
        dp = new int[n+1];

        Arrays.fill(dp, -1);

        int memoization = steps1(n);

        System.out.println("Memoization: " + memoization);

        // Tabulation
        dp[0] = 1;
        dp[1] = 1;
        int tabulation = steps2(n);

        System.out.println("Tabulation: " + tabulation);


    }

    // mempoization
    static int steps1(int n){
        if(n==0) return 0;
        if(n==1) return 1;


        if(dp[n]!=-1) return dp[n];

        int ans = steps1(n-1) + steps1(n-2);
        dp[n] = ans;
        return ans;
    }

    // tabulation
    static int steps2(int n){

        for(int i=2;i<=n;i++){
            dp[i] = dp[i-1] + dp[i-2];
        }

        return dp[n];
    }
}

/*
How to identify DP problem:

1) total number of ways
2) minimal or maximum
3) try all possible ways -> count / best ways

how to solve:

1) Try to represent the problems in terms of index
2) Do all possible stuffs on that index according to the problem statement
3) Combine all possible results:
    Sum of all stuffs -> count all ways
    minimum of all stuffs -> find minimum

 */