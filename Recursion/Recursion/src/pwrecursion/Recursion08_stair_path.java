package pwrecursion;

// if there are n stairs find number of steps if we can take 1 or 2 steps at one time

public class Recursion08_stair_path {
    static void main(String[] args) {
        System.out.println(stairs(5));
    }

    static int stairs(int n){
        if(n==2) return 2;
        if(n==1) return 1;

        return stairs(n-1) + stairs(n-2);
    }
}
