package Recursion;

import java.util.Scanner;

public class Factorial {
    public static int factorial(int n){
        if(n==1) return 1;
        int f1 = factorial(n-1);
        int f2 = n * f1;
        return f2;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        System.out.print(factorial(n));
    }
}
