package DynamicProgramming;

import java.util.Scanner;

//memoized-dp-version

public class Fibonacci {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int ans = fibo(n, new int[n+1]);
        System.out.print(ans);
    }

    public static int fibo(int n, int[]dp){
        if(n==0 || n==1) return n;

        if(dp[n] !=0){
            return dp[n];
        }

        int ans = fibo(n-1, dp) + fibo(n-2, dp);
        dp[n] = ans;
        return ans;
    }
}
