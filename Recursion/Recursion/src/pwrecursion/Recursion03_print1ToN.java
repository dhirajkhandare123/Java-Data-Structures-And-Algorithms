package pwrecursion;

// print 1 to N (recursion)

public class Recursion03_print1ToN {
    static void main(String[] args) {
//        print1ToN(5);
        printNTo1(5);
    }

    static void print1ToN(int n){
        if(n==0) return; // return condition
        print1ToN(n-1); //call
        System.out.println(n); // work (prints n after the recursive call)
    }

    static void printNTo1(int n) {
        if (n == 0) return;          // base case (return condition)
        System.out.println(n);       // work (prints n before the recursive call)
        printNTo1(n - 1);            // recursive call
    }
}
