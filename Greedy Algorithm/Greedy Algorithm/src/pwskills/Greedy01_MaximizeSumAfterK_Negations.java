package pwskills;

import java.util.PriorityQueue;

public class Greedy01_MaximizeSumAfterK_Negations {
    static void main(String[] args) {
        int []arr = {5,-1,0,3,4};
        int k = 3;

        System.out.println(largestSumAfterKNegations(arr, k));
    }

    static int largestSumAfterKNegations(int []arr, int k){
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int sum = 0;
        for(int ele : arr) pq.add(ele);
        for(int ele : arr) sum += ele;

        while(k>0){
            int ele = pq.peek();
            if(ele == 0){
                break;
            }
            else{
                sum = sum - ele;
                pq.remove();
                pq.add(-1 * ele);
                sum = sum + (-ele);
            }
            k--;
        }

        return sum;
    }
}
