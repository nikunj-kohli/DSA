package Recursion;

import java.util.Scanner;

public class printDecreasing {
    public static void printd(int n){
        if(n<1) return;
        System.out.println(n);
        printd(n-1);
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        printd(n);
    }
}
