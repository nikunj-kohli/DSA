package Recursion;

import java.util.Scanner;

public class FloodFill {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();
        int[][]map = new int[n][m];
        for(int i = 0; i<n; i++){
            for(int j = 0; j<m; j++){
                map[i][j]=in.nextInt();
            }
        }

        boolean [][] visited = new boolean[n][m];
        flood(map, 0, 0, "", visited);


    }

    public static void flood(int[][]maze, int row, int col, String str, boolean visited[][]){
        if(row<0 || col<0 || row>=maze.length ||col>= maze[0].length ||  maze[row][col]==1  || visited[row][col]==true){
            return;
        }

        if(row== maze.length-1 && col== maze[0].length-1){
            System.out.println(str+" ");
            return;
        }

        visited[row][col]=true;
        flood(maze, row-1, col, str+"t", visited);
        flood(maze, row, col-1, str+"l", visited);
        flood(maze, row+1, col, str+"d", visited);
        flood(maze, row, col+1, str+"r", visited);
        visited[row][col]=false;
    }
}
