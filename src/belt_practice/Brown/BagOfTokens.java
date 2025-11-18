package belt_practice.Brown;

import java.util.Arrays;
import java.util.Scanner;

public class BagOfTokens {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] tokens = new int[n];
        for (int i = 0; i < n; i++) {
            tokens[i]=in.nextInt();
        }
        int power = in.nextInt();

        Arrays.sort(tokens);
        int l = 0;
        int r = tokens.length-1;
        int score = 0;
        int max = 0;
        while(l<=r){
            if(power>=tokens[l]){
                power -= tokens[l];
                score++;
                l++;
                max = Math.max(max, score);
            }

            else if (score>=1){
                power+=tokens[r];
                score--;
                r--;
            }

            else{
                break;
            }

        }

        System.out.print(max);
    }
}
