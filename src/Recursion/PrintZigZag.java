package Recursion;

import java.util.Scanner;

public class PrintZigZag {
    public static void pop(int n){
        if(n==0) return;
        System.out.println(n);
        pop(n-1);
        System.out.println(n);
        pop(n-1);
        System.out.println(n);
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        pop(n);
    }
}
