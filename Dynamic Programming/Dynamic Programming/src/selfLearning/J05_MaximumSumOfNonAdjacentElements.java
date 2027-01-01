package selfLearning;

public class J05_MaximumSumOfNonAdjacentElements {
    static int []dp;
    public static void main(String[] args) {

        int[] arr = {2, 1, 4, 9};

        int n = arr.length;

        dp = new int[n];
        dp[0] = arr[0];

        System.out.println(solve(arr));
    }

    static int solve(int []arr){
        int n = arr.length;
        for(int i=1;i<arr.length;i++){
            int pick = arr[i];

            if(i>1){
                pick = arr[i] + dp[i-2];

            }

            int skip = dp[i-1];

            dp[i]=Math.max(pick, skip);
        }

        return dp[n-1];
    }

    
}

/*

Given an array of integers, find the maximum sum of elements such that no two selected elements are adjacent.

You can select any element, but if you select an element, you cannot select its adjacent elements.

arr = [2, 1, 4, 9]


Possible selections:
- 2 + 4 = 6
- 2 + 9 = 11
- 1 + 9 = 10
- 4 = 4
Answer: 11
Because we select 2 and 9.

 */