package belt_practice.Brown;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class NQueens {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [][] chess = new int[n][n];
        List<List<String>> result = new ArrayList<>();
        solve(chess, 0, result);

        for(List<String> board : result){
            for(String row : board){
                System.out.println(row);
            }
            System.out.println();
        }

    }

    public static void solve(int[][]chess, int row, List<List<String>> result){
        if(row==chess.length){
            result.add(construct(chess));
            return;
        }

        for(int col = 0; col< chess.length; col++) {
            if (isValid(chess, row, col)) {
                chess[row][col] = 1;
                solve(chess, row + 1, result);
                chess[row][col] = 0;
            }
        }
    }

    public static boolean isValid(int [][] chess, int row, int col){
        for(int i = 0; i<row; i++){
            if(chess[i][col]==1){
                return false;
            }
        }

        for(int i = row - 1, j =col-1; i>=0 && j>=0; i--, j--){
            if(chess[i][j]==1){
                return false;
            }
        }

        for(int i = row - 1, j =col+1; i>=0 && j< chess.length  ; i--, j++){
            if(chess[i][j]==1){
                return false;
            }
        }

        return true;
    }


    public static List<String> construct(int [][] chess){
        List<String>list = new ArrayList<>();
        for(int [] row : chess){
            StringBuilder sb = new StringBuilder();
            for(int cell : row){
                sb.append(cell==1 ? 'Q' : '.');
            }
            list.add(sb.toString());
        }
        return list;
    }
}
