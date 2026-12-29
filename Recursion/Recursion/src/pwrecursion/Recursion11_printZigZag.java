package pwrecursion;
// Print zigzag numbers
// input: 2
// output: 211121112

public class Recursion11_printZigZag {
    static void main(String[] args) {
        printZigZag(2);
    }

    static void printZigZag(int n){
        if(n==0) return;
        System.out.print(n);
        printZigZag(n-1);
        System.out.print(n);
        printZigZag(n-1);
        System.out.print(n);
    }
}
