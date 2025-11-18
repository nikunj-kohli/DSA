package Recursion;

import java.util.Scanner;

public class TargetSubset {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=in.nextInt();
        }
        int tar = in.nextInt();
        target(arr, 0, "", 0, tar);
    }

    public static void target(int [] arr, int idx, String set, int sos, int tar){
        if(idx==arr.length){
            if(sos==tar){
                System.out.print("| "+set+" |");
            }
            return;
        }
        target(arr, idx+1, set+arr[idx]+" ,", sos+arr[idx], tar );
        target(arr, idx+1, set, sos, tar );

    }
}
