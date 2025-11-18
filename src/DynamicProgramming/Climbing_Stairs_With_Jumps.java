package DynamicProgramming;

import java.util.Scanner;

public class Climbing_Stairs_With_Jumps {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }

        //as usual create a dp array of n+1 size
        int [] dp = new int[n+1];

        //we are computing value from end so keep end value of dp as 1
        dp[n] = 1;

        for (int i = n-1; i>=0; i--){
            for(int j = 1; j<=arr[i] && i+j<dp.length; j++){
                dp[i] += dp[i+j];
            }
        }

        System.out.print(dp[0]);
    }
}
