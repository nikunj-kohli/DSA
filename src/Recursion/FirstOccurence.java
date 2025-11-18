package Recursion;

import java.util.Scanner;

public class FirstOccurence {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[]arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=in.nextInt();
        }
//        int idx = in.nextInt();
        int x = in.nextInt();
        System.out.print(firstindex(arr, 0, x));
    }

    public static int firstindex(int [] arr, int idx, int x){
        if(idx== arr.length){
            return -1;
        }

        if(arr[idx]==x){
            return idx;
        }
        else{
        int fiisa = firstindex(arr, idx+1, x);
            return fiisa;
        }
    }
}
