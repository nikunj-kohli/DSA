package belt_practice.blue;

import java.util.Scanner;

public class Kdifference {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int []arr = new int[n];
        for(int i = 0; i<n; i++){
            arr[i]=in.nextInt();
        }
        int k = in.nextInt();
        boolean flag = false;
        for(int i = 0; i<n; i++){
            for(int j = 0; j<n ;j++){
                if(arr[j]-arr[i]==k){
                    flag = true;
                }

            }
        }
        System.out.print(flag ? "1":"0");
    }
}
