package Recursion;

import java.util.Scanner;

public class Permutations {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String str = in.nextLine();
        permutation(str, "");
    }

    public static void permutation(String str, String que){

        if(str.length()==0){

                System.out.print(que + " ");
                return;
            
        }

        for(int i = 0; i<str.length(); i++){
        char ch = str.charAt(i);
        String rest = str.substring(0, i)+str.substring(i+1);
            permutation(rest, ch+que);
        }
    }
}
