package pwrecursion;

// find nth fibonacci number

public class Recursion06_fibonacci {
    static void main(String[] args) {
        int n = 8;
        int ans = fibo(n);

        System.out.println(ans);
    }

    static int fibo(int n){
        if(n==1 || n==2) return 1;
        return fibo(n-1) + fibo(n-2);
    }
}
