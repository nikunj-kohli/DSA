package Recursion;

import java.util.ArrayList;
import java.util.Scanner;

public class PrintingKeypadCombination {

    static String[] codes = {".", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tu", "vwx", "yz"};



    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String ass = in.nextLine();
        printKPC(ass, "");
    }

    public static void printKPC(String ques, String ans){
        if(ques.length()==0){
            System.out.print(ans+" ");
            return;
        }

        char ch = ques.charAt(0);
        String rest = ques.substring(1);
        String ca = codes[ch-'0'];
        for(int i = 0; i<ca.length(); i++){
            char a = ca.charAt(i);
            printKPC(rest, ans+a);
        }
    }
}
