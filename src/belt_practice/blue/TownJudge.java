package belt_practice.blue;

import java.util.Scanner;

public class TownJudge {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();
        int [] trustcount = new int[n+1];
        int[][]trust = new int[m][2];
        for(int i = 0; i<m; i++){
            int a = in.nextInt();
            int b = in.nextInt();
            trustcount[a]--;
            trustcount[b]++;
        }


        for(int i = 1; i<=n; i++){
            if(trustcount[i]==n-1){
                System.out.print(i);
                return;
            }

        }
                System.out.print(-1);

    }
}
