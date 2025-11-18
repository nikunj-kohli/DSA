package Recursion;

import java.util.ArrayList;
import java.util.Scanner;

public class GetStairPath {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        ArrayList<String> result = getsstairpath(n);
        System.out.print(result);
    }

    public static ArrayList<String> getsstairpath(int n){

        if(n==0){
            ArrayList<String> ass = new ArrayList<>();
            ass.add("");
            return ass;
            //2^0 = 1
            //we are saying if there are 0 stairs to follow then we still have 1 work to do; not 0.
        }

        else if(n<0){
            //if n = -ve there is no way, in 0 there was still 1
            //consider this example, if you come to -ve just imagine that you are inside the surface and now cannot come up but just go down
            ArrayList<String> brass = new ArrayList<>();
            return brass;
        }

        ArrayList<String> path1= getsstairpath(n-1);
        ArrayList<String> path2= getsstairpath(n-2);
        ArrayList<String> path3= getsstairpath(n-3);

        ArrayList<String> paths = new ArrayList<>();

        for(String i : path1){
            paths.add(1+i);
        }

        for(String i : path2){
            paths.add(2+i);
        }

        for(String i : path3){
            paths.add(3+i);
        }

        return paths;
    }
}
