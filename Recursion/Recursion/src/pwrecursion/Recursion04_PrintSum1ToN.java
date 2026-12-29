package pwrecursion;
// print Sum from 1 to N (recursion)
public class Recursion04_PrintSum1ToN {
    static void main(String[] args) {
        int ans = printSum1ToN(5);
        System.out.println(ans);
    }

    static int printSum1ToN(int n){
        if(n==0) return 0;
        return n + printSum1ToN(n-1);
    }
}
