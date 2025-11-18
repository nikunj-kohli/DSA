package Greedy;
//follow up question on coding ninja

import java.util.Arrays;
import java.util.Scanner;

public class ShortestJobFirst {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[]arr = new int[n];
        for(int i = 0; i<n; i++){
            arr[i]=in.nextInt();
        }

        Arrays.sort(arr);
        int waitavg = 0;
        int t = 0;
        for (int i = 0; i < n; i++) {
            waitavg+=t;
            t=arr[i];
        }
        System.out.print(waitavg/ arr.length);
    }
}
