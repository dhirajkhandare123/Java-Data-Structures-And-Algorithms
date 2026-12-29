
import java.util.Collections;
import java.util.PriorityQueue;

// find kth smallest element

public class Heap01{
    public static void main(String[] args) {
        int []arr = {23, 44, 12, 8, 5, 6, 43};
        int k = 3;

       // System.out.println(kthSmallestBruteForce(arr, k));
        System.out.println(usingMaxHeap(arr, k));
    }





    static int kthSmallestBruteForce(int []arr, int k){
        int n = arr.length;

        // selection sort
        for(int i=0;i<n-1;i++){
            int minIdx = i;
            for(int j=i+1;j<n;j++){
                if(arr[j] < arr[minIdx]){
                    minIdx = j;
                }
            }

            // swapping
            int temp = arr[i];
            arr[i] = arr[minIdx];
            arr[minIdx] = temp;
        }

        return arr[k-1];
    }



    static int usingMaxHeap(int []arr, int k){
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for(int ele : arr){
            System.out.println("Added element:"+pq.add(ele));
            if(pq.size() > k) {
                System.out.println("Removed Element:"+pq.remove());
            }     
        }
        return pq.peek();
    }
}
/*
        int []arr = {23, 44, 12, 8, 5, 6, 43};
        int k = 3;
*/