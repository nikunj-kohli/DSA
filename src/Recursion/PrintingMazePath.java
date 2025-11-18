package Recursion;

import java.util.Scanner;

public class PrintingMazePath {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();
        printmaze(1, 1, n, m, "");
    }

    public static void printmaze(int sr, int sc, int dr, int dc, String str){
        if(sc==dc&&sr==dr){
            System.out.print(str+" ");
            return;
        }

        if(sc>dc || sr>dr){
            return;
        }

        printmaze(sr+1, sc, dr, dc, str+"h");
        printmaze(sr, sc+1, dr, dc, str+"v");
    }
}
