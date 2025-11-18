package Recursion;

import java.util.Scanner;

public class Power {
    public static long power(int x, int n){
        if(n==0){
            return 1;
        }
        long p1 = power(x, n-1);
        long p2 = x * p1;
        return p2;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int x = in.nextInt();
        int n = in.nextInt();
        System.out.print(power(x, n));

    }
}
