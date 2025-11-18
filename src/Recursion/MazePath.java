package Recursion;

import java.util.ArrayList;
import java.util.Scanner;

public class MazePath {


    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt(); //dest row
        int m = in.nextInt(); // dest col

        ArrayList<String> result = getmazepath(1, 1, m, n);
        System.out.print(result +" "+ result.size());

    }
    public static ArrayList<String> getmazepath(int sr, int sc, int dr, int dc){

        if(sc==dr && sc==dc){
            ArrayList<String> ms = new ArrayList<>();
            ms.add("");
            return ms;
        }
        ArrayList<String> hpaths = new ArrayList<>();
        ArrayList<String> vpaths = new ArrayList<>();
        ArrayList<String> paths = new ArrayList<>();

        if(sc<dc){
            hpaths = getmazepath(sr, sc+1, dr, dc);
        }

        if(sr<dr){
            vpaths=getmazepath(sr+1, sc, dr, dc);
        }

        for(String i : hpaths){
            paths.add("h"+i);
        }

        for(String i : vpaths){
            paths.add("v"+i);
        }

        return paths;


    }

}
