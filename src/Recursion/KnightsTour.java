package Recursion;

import java.util.Scanner;

public class KnightsTour {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();
        int c = in.nextInt();

        int [][]chessboard = new int[n][n];
        printknighttour(chessboard, m, c, 1);


    }

    public static void printknighttour(int [][]chess, int row, int col, int move){

        if(row<0 || col<0 || row>= chess.length || col>=chess.length || chess[row][col]>0){
            return;
        } else if (move== chess.length* chess.length) {
            chess[row][col]=move;
            displayboard(chess);
            chess[row][col]=0;
            return;
        }

        chess[row][col]=move;
        printknighttour(chess, row-2, col+1, move+1);
        printknighttour(chess, row-1, col+2, move+1);
        printknighttour(chess, row+1, col+2, move+1);
        printknighttour(chess, row+2, col+1, move+1);
        printknighttour(chess, row+2, col-1, move+1);
        printknighttour(chess, row+1, col-2, move+1);
        printknighttour(chess, row-1, col-2, move+1);
        printknighttour(chess, row-2, col-1, move+1);
        chess[row][col]=0;
    }

    public static void displayboard(int[][]chess){
        for(int i = 0; i< chess.length; i++){
            for(int j = 0; j< chess.length; j++){
                System.out.print(chess[i][j]+" ");
            }
            System.out.println();
        }
    }
}
