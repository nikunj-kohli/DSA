package DynamicProgramming;

import java.util.Scanner;

public class Min_Cost_Path {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();
        int [][] grid = new int [n][m];
        for (int i = 0; i < n; i++) {
            for(int j = 0; j<m; j++){
                grid[i][j] = in.nextInt();
            }
        }

        int [][] dp = new int[n][m];
        for(int i = n-1; i>=0; i--){
            for(int j = m-1; j>=0; j--){
                if(i==n-1 && j==m-1){
                    dp[i][j] = grid[i][j];
                }

                else if(i==n-1){
                    dp[i][j] = dp[i][j+1] + grid[i][j];
                }

                else if(j==m-1){
                    dp[i][j] = dp[i+1][j] + grid[i][j];
                }

                else{
                    dp[i][j] = Math.min(dp[i][j+1], dp[i+1][j]) + grid[i][j];
                }
            }
        }
        System.out.print(dp[0][0]);
    }
}
