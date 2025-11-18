package Recursion;

import java.util.Scanner;

public class Power_logarithmic {
    public static int power(int x, int n){
        if(n==0) return 1;
        int p2 = 0;
        if(n%2==0) {
            int p1 = power(x, n/2);
            p2 = p1 * p1;
        }
        else{
            int p1 = power(x, (n-1)/2);
            p2 = p1 * p1 * x;
        }
        return p2;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int x = in.nextInt();
        int n = in.nextInt();

        System.out.print(power(x, n));
    }
}
