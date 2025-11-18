package belt_practice.Brown;

import java.util.Scanner;

public class MaxGold {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();
        int [][] grid = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                grid[i][j]=in.nextInt();
            }
        }

        int max = 0;


        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if(grid[i][j]!=0){
                    int current = gold(grid, i, j);
                    max = Math.max(max, current);
                }
            }
        }
        System.out.print(max);
    }


    public static int gold(int [][] grid, int i, int j){
        int row = grid.length;
        int col = grid[0].length;

        if(i<0 || i>=row || j<0 || j>=col || grid[i][j]==0){
            return 0;
        }

        int current = grid[i][j];
        grid[i][j]=0;
        int up = gold(grid, i - 1, j);
        int down = gold(grid, i + 1, j);
        int left = gold(grid, i, j-1);
        int right = gold(grid, i, j+1);
        grid[i][j]=current;
        return current + Math.max(Math.max(up, down), Math.max(left, right));
    }
}
