package Recursion;

import java.util.Scanner;

public class PrintingSubsequence {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String str = in.nextLine();
        printss(str, "");
    }

    public static void printss(String ques, String ans){
        if(ques.length()==0){
            System.out.println(ans);
            return;
        }
        char ch = ques.charAt(0);
        String rest = ques.substring(1);
        printss(rest, "");
        printss(rest, ans+ch);
    }
}
