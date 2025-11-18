package Recursion;

import java.util.Scanner;

public class ALLindices {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[]arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=in.nextInt();
        }
//        int idx = in.nextInt();
        int x = in.nextInt();

        int [] ni = lastindex(arr, 0, x, 0);

        if(ni.length==0){
            System.out.println();
            return;
        }

        for(int i = 0; i<ni.length; i++){
            System.out.print(ni[i]+" ");
        }

    }

    public static int[] lastindex(int [] arr, int idx, int x, int counter){
        if(idx== arr.length){
            return new int[counter];
        }


        if(arr[idx]==x){
            int [] iarr = lastindex(arr, idx+1, x, counter+1);
            iarr[counter]=idx;
            return iarr;
        }
        else{
            int [] iarr = lastindex(arr, idx+1, x, counter);
            return iarr;
        }
    }
}
