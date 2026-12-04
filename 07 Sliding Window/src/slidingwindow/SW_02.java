/*
Average of All Subarrays of Size K

Problem Statement:

Given an integer array and an integer k, find the average of every contiguous subarray of size k.

 */

package slidingwindow;

public class SW_02 {
    static void main(String[] args) {
        int[] arr = {1, 3, 2, 6, -1, 4, 1, 8, 2};
        int k = 5;
        int n = arr.length;
        float []res = new float[n-k+1];

        int sum=0;
        float avg=0;

        for(int i=0;i<k;i++){
            sum += arr[i];
        }

        avg = (float) sum/k;
        res[0] = avg;

        int i=1;
        int j=k;

        int prevSum = sum;

        while(j<n){
            int currSum = prevSum + arr[j] - arr[i-1];
            avg = (float) currSum/k;
            res[i] = avg;
            prevSum=currSum;
            i++;
            j++;
        }

        for(float m : res){
            System.out.print(m + " | ");
        }
    }
}
