package pwrecursion;

public class Recursion09_maze {
    static void main(String[] args) {
        int ans = maze(0, 0, 2, 2);
        System.out.println(ans);
    }

    static int maze(int sr, int sc, int er, int ec){
        if(sr>er || sc>ec) return 0;
        if(sr==er && sc==ec) return 1;
        int rightways = maze(sr, sc + 1, er, ec);
        int downways = maze(sr + 1, sc, er, ec);
        int totalways = rightways + downways;
        return totalways;
    }
}
