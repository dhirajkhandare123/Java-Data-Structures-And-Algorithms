/*
Min Cost to Connect Ropes

Given an array, arr[] of rope lengths, connect all ropes into a single rope with 
the minimum total cost. The cost to connect two ropes is the sum of their lengths. 
Return the minimum possible cost.

Examples:

Input: arr[] = [4, 3, 2, 6]
Output: 29
Explanation: First connect 2 and 3 to get [4, 5, 6] with a cost of 5, then 
connect 4 and 5 to get [9, 6] with a cost of 9, and finally connect 9 and 6 to 
get one rope with a cost of 15, giving a total minimum cost of 29. Any other order, 
such as connecting 4 and 6 first, results in a higher total cost of 38.

*/

import java.util.PriorityQueue;

public class Heap03{
    public static void main(String[] args) {
        
    }
    public int minCost(int[] arr) {
        // code here
        int minCost = 0;
        int n = arr.length;
        int k = 2;
        
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        
        for(int ele: arr){
            pq.add(ele);
        }
        
        while(!pq.isEmpty() && pq.size() > 1){
            int n1 = pq.remove();
            int n2 = pq.remove();
            int cost = n1+n2;
            minCost += cost;
            pq.add(cost);
        }
        
        return minCost;
    }
}