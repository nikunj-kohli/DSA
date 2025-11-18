package Greedy;

import jdk.jshell.Snippet;

import java.util.Scanner;

//there are 3 sols in notes, here we will use most optimal
public class Candy {
    public static int candy(int[]ratings){
        int n = ratings.length;
        int sum=1, i = 1;
        while(i<n){
            //flat
            if(ratings[i]==ratings[i-1]){
                sum++;
                i++;
                continue;
            }

            int peak = 1;

            //up
            while(i<n && ratings[i]>ratings[i-1]){
                peak++;
                sum+=peak;
                i++;
            }


            //down
            int down = 1;
            while(i<n && ratings[i]<ratings[i-1]){
                sum+=down;
                i++;
                down++;
            }
                if(down>peak){
                    sum+=down-peak;
                }


        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] ratings = new int[n];
        for (int i = 0; i < n; i++) {
            ratings[i]=in.nextInt();
        }
        int result = candy(ratings);
        System.out.print(result);
    }
}
