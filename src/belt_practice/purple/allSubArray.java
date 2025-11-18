package belt_practice.purple;

import java.util.Scanner;

public class allSubArray {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int[n];
        for(int i = 0; i<n; i++){
            arr[i]=in.nextInt();
        }




        for (int i = 0; i<n; i++){
            for(int j = i; j<n; j++){
                for(int k = i; k<=j; k++){
                    System.out.print(arr[i]+" ");
                }
                System.out.println();
            }
        }
    }
}
