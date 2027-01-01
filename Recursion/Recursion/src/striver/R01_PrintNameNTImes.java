package striver;

public class R01_PrintNameNTImes {
    static void main(String[] args) {
        int n = 5;
        printNameReverse(n);
        System.out.println("===============");
        printName(n);
    }

    static void printNameReverse(int n){
        if(n==0) return;

        System.out.println(n + " Dhiraj");

        printNameReverse(n-1);
    }

    static void printName(int n){
        if(n==0) return;

        printName(n-1);

        System.out.println(n + " Dhiraj");


    }
}
