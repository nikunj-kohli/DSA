package Greedy;

import java.util.Arrays;
import java.util.Scanner;

public class MinNoOfplatformrequired {



    public static int minplat(int[]arrival, int []departure){
        int n = arrival.length;
        Arrays.sort(arrival);
        Arrays.sort(departure);

        int count = 0;
        int maxcount = 0;
        int i = 0;
        int j = 0;
        while(i<n&&j<n){
            if(arrival[i]<=departure[j]){
                count++;
                i++;
            }
            else{
                count--;
                j++;
            }
            maxcount=Math.max(maxcount,count);
        }
        return maxcount;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int []arrival = new int[n];
        int []departure = new int[n];
        for(int i = 0; i<n; i++){
            arrival[i]=in.nextInt();
            departure[i]=in.nextInt();
        }
        int x = minplat(arrival, departure);
        System.out.print(x);

    }
}
