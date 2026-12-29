/*

Given an array arr[], where each element is at most k positions away from its correct position in the sorted order. Your task is to restore the sorted order of arr[] by rearranging the elements in place.

Examples:

Input: arr[] = [2, 3, 1, 4], k = 2
Output: [1, 2, 3, 4]
Explanation: All elements are at most k = 2 positions away from their correct positions.
Element 1 moves from index 2 to 0
Element 2 moves from index 0 to 1
Element 3 moves from index 1 to 2
Element 4 stays at index 3
*/
import java.util.PriorityQueue;

public class Heap02 {
    public static void main(String[] args) {
        int []arr = { 6, 5, 3, 2, 8, 10, 9};
        int k = 3;
        nearlySorted(arr, k);

        for(int ele : arr){
            System.out.print(ele + " "); 
        }

        System.out.println();

    }

    static void nearlySorted(int[] arr, int k) {
        // code here
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int idx = 0;
        
        for(int ele : arr){
            pq.add(ele);
            if(pq.size() > k) {
                arr[idx] = pq.remove();
                idx ++;
            }
        }
        
        while(!pq.isEmpty()){
            arr[idx] = pq.remove();
            idx++;
        }
    }

}
