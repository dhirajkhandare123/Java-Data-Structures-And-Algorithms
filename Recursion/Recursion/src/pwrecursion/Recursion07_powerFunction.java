package pwrecursion;

public class Recursion07_powerFunction {
    static void main(String[] args) {
//        System.out.println(power1(3,2));
        System.out.println(power2(3,3));
    }

    // time complexity O(n)
    static int power1(int x, int n){
        if(n==1) return x;
        return x * power1(x, n-1);
    }

    // optimal solution
    // time complexity O(logn)
    static int power2(int x, int n){
        if(n==0) return 1;
        if(n==1) return x;

        int ans = power2(x, n/2);
        if(n%2==0) return ans * ans;
        else return ans * ans * x;
    }
}
