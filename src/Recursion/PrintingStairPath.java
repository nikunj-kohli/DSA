package Recursion;

import java.util.Scanner;

public class PrintingStairPath {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        printstairs(n,"");

    }

    public static void printstairs(int n, String str){

        if(n<0){
            return;
        }

        if(n==0){
            System.out.print(str+" ");
            return;
        }


        printstairs(n-1, str+"1");
        printstairs(n-2, str+"2");
        printstairs(n-3, str+"3");
    }
}
