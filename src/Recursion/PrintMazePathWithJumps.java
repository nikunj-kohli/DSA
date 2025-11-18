package Recursion;

import java.util.Scanner;

public class PrintMazePathWithJumps {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();
        mazepath(1, 1, n, m, "");

    }

    public static void mazepath(int sr, int sc, int dr, int dc, String str){

        if(sr==dr && sc==dc){
            System.out.print(str+" ");
            return;
        }
        if(sr>dr || sc>dc){
            return;
        }

        for(int i = 1; i<=dr-sr; i++){
        mazepath(sr+i, sc, dr, dc, str+"v"+i);
        }
        for(int i = 1; i<=dc-sc; i++){
        mazepath(sr, sc+i, dr, dc, str+"h"+i);
        }

        for(int i = 1; i<=dc-sc && i<=dr-sr; i++){
        mazepath(sr+i, sc+i, dr, dc, str+"d"+i);
        }

    }
}
