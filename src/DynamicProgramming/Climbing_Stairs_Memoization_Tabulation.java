package DynamicProgramming;

import java.util.Scanner;

//normal code + adding possibility in array
//only allowed 1, 2, 3 jumps
//more like a downhill from n to 0
public class Climbing_Stairs_Memoization_Tabulation {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
//        int [] dp = new int [n+1];
//        Arrays.fill(dp, -1);
//        System.out.println(climb(n, dp));

        //tabulation
        System.out.print(tab(n));



    }




    //memoization
    public static int climb(int n, int[]dp){
        if(n==0){
            return 1;
        }
        if(n<0){
            return 0;
        }

        if(dp[n]!=-1){
            return dp[n];
        }

        int a = climb(n-1, dp);
        int b = climb(n-2, dp);
        int ans = a+b;
        dp[n] = ans;
        return ans;
    }


    //tabulation
    public static int tab(int n){
        int [] dp = new int[n+1];

        dp[0] = 1;

        for(int i = 1; i<=n; i++){
            if(i==1){
                dp[i] = dp[i-1];
            }

            else if (i==2){
                dp[i] = dp[i-1] + dp[i-2];
            }

            else{
                dp[i] = dp[i-1] + dp[i-2] + dp[i-3];
            }
        }

        return dp[n];
    }
}
