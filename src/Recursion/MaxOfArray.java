package Recursion;

import java.util.Scanner;

public class MaxOfArray {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[]arr= new int[n];
        for(int i = 0; i<n; i++){
            arr[i]=in.nextInt();
        }
        int max = maxofarray(arr, 0);
        System.out.print(max);
    }

    public static int maxofarray(int [] arr, int idx){
        if(idx==arr.length-1){
            return arr[idx];
        }
        int misa = maxofarray(arr, idx+1);
        if(misa<arr[idx]){
            return arr[idx];
        }
        else{
            return misa;
        }
    }
}
