package Recursion;

import java.util.Scanner;

public class LastOccurence {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[]arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=in.nextInt();
        }
//        int idx = in.nextInt();
        int x = in.nextInt();
        System.out.print(lastindex(arr, arr.length-1, x));
    }

    public static int lastindex(int [] arr, int idx, int x){
        if(idx== 0){
            return -1;
        }

        if(arr[idx]==x){
            return idx;
        }
        else{
            int fiisa = lastindex(arr, idx-1, x);
            return fiisa;
        }
    }
}
