package Recursion;

import java.util.ArrayList;
import java.util.Scanner;

public class Subsequence {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String str = in.nextLine();
        ArrayList<String> res = gss(str);
        System.out.print(res);
    }

    public static ArrayList<String> gss(String str){
        if(str.length()==0){
            ArrayList<String> hell = new ArrayList<>();
            hell.add("");
            return hell;
        }
        char ch = str.charAt(0);
        String ros = str.substring(1);
        ArrayList<String> rres = gss(ros);

        ArrayList<String> mid = new ArrayList<>();
        for(String i:rres){
            mid.add(""+ i);
            mid.add(ch + i);
        }
        return mid;

    }
}
