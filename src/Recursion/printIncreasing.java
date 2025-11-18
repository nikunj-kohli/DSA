package Recursion;

import java.util.Scanner;

public class printIncreasing {

    public static void pi(int n){
        if(n==0) return;
        pi(n-1);
        System.out.println(n);
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        pi(n);
    }
}
