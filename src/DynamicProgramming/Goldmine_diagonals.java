package DynamicProgramming;

import java.util.Scanner;

public class Goldmine_diagonals {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();
        int [][] grid = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                grid[i][j] = in.nextInt();
            }
        }


        int [][] dp = new int[n][m];
        for(int j = m-1; j>=0; j--){
            for(int i = n-1; i>=0; i--){
                if(j==m-1){
                    dp[i][j] = grid[i][j];
                }

                else if(i==0){
                    dp[i][j] = grid[i][j] + Math.max(dp[i][j+1], dp[i+1][j+1]);
                }

                else if(i==n-1){
                    dp[i][j] = grid[i][j] + Math.max(dp[i][j+1], dp[i-1][j+1]);
                }

                else{
                    dp[i][j] = grid[i][j] + Math.max(dp[i][j+1], Math.max(dp[i+1][j+1], dp[i-1][j+1]));
                }
            }
        }


        int max = dp[0][0];
        for(int i = 1; i<n; i++){
            max = Math.max(max, dp[i][0]);
        }

        System.out.print(max);
    }
}


//use this test case
//5
//25
//        40 51 36 26 46 82 82 79 4 81 56 52 63 76 51 10 30 43 37 43 53 93 81 46 63
//        62 49 59 75 5 36 73 94 70 25 1 57 14 20 58 38 31 58 75 22 87 4 20 23 33
//        67 47 95 42 2 56 73 66 22 57 64 66 72 7 53 1 77 56 7 45 4 52 11 50 1
//        91 42 1 90 7 44 97 19 63 73 45 0 61 31 27 49 50 95 55 83 60 51 74 87 32
//        62 47 94 61 10 44 83 14 53 7 39 53 44 21 91 70 38 76 97 5 42 16 39 14 89

//expected is 1833


