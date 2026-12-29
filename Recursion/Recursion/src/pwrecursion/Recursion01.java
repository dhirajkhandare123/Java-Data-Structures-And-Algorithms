package pwrecursion;

public class Recursion01 {
    static void main(String[] args) {
        int n = 5;

//        greetings(5);

        greetingsReverse(5);
    }

    static void greetingsReverse(int n){
        if(n==0) return;
        System.out.println(n + ": Good Morning");
        greetings(n-1);
    }

    static void greetings(int n){
        if(n==0) return;
        greetings(n-1);
        System.out.println(n + ": Good Morning");

    }
}
