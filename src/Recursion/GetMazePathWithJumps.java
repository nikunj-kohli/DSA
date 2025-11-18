package Recursion;

import java.util.ArrayList;
import java.util.Scanner;

public class GetMazePathWithJumps {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();
        ArrayList<String> result =  getmaze(1, 1, n, m);
        System.out.println(result);
        System.out.println(result.size());

    }


    public static ArrayList<String> getmaze(int sr, int sc, int dr, int dc){

        if(sr==dr && sc==dc){
            ArrayList<String> ass = new ArrayList<>();
            ass.add("");
            return ass;
        }

        ArrayList<String> paths = new ArrayList<>();
        //horizontal
        for(int i = 1; i<=dc-sc; i++){
            ArrayList<String> hpath = getmaze(sr, sc+i, dr, dc);
            for(String j : hpath){
                paths.add("h"+i+j);
            }
        }

        for(int i = 1; i<=dr-sr; i++){
            ArrayList<String> vpath = getmaze(sr+i, sc, dr, dc);
            for(String j : vpath){
                paths.add("v"+i+j);
            }
        }

        for(int i = 1; i<=dc-sc && i<=dr-sr; i++){
            ArrayList<String> dpath = getmaze(sr+i, sc+i, dr, dc);
            for(String j : dpath){
                paths.add("d"+i+j);
            }
        }

        return paths;
    }
}
