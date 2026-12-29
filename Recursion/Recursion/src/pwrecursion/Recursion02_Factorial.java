package pwrecursion;

// Make a function which calculate factorial of n
// using  recursion.

public class Recursion02_Factorial {
    static void main(String[] args) {
        //System.out.println(factorial(5));
        System.out.println(factorial2(5));

    }

    static int factorial(int n){
        if(n==1 || n==0) return 1;
        int fact = n * factorial(n-1);
        return fact;
    }

    static int factorial2(int n){
        if(n==1 || n==0) return 1;
        int fact = 1;
        for(int i = 1; i<=n;i++){
            fact = fact * i;
        }
        return fact;
    }
}
