package slidingwindow;

public class SW_01 {
    static void main(String[] args) {
        int []arr = {1,5,2,7,8,3,4,5,6,7,8,9,9,9,9};
        int n = arr.length;
        int k = 4;
        int maxSum = Integer.MIN_VALUE;
        int preSum=0;
        int maxIdx=-1;

        for(int i=0;i<k;i++){
            preSum+=arr[i];
        }

        maxSum=preSum;

        int i=1;
        int j=k;

        while(j<n){
            int currSum = preSum + arr[j] - arr[i-1];

            if(currSum > maxSum){
                maxSum = preSum;
                maxIdx = i;
            }

            preSum = currSum;

            i++;
            j++;

        }

        System.out.println("Maximum Sum: " + maxSum);
        System.out.println("Maximum index: " + maxIdx);
    }
}
