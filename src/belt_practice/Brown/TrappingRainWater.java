package belt_practice.Brown;

import java.util.Scanner;

public class TrappingRainWater {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=in.nextInt();
        }
        if(n==0){
            System.out.print(0);
            return;
        }

        int [] leftmax = new int[n];
        int [] rightmax = new int[n];

        leftmax[0]=arr[0];
        for (int i = 1; i < n; i++) {
            leftmax[i] = Math.max(arr[i], leftmax[i-1]);
        }

        rightmax[n-1]=arr[n-1];
        for (int i = n-2; i >=0 ; i--) {
            rightmax[i]=Math.max(arr[i], rightmax[i+1]);
        }

        int water = 0;
        for (int i = 0; i < n; i++) {
            water += Math.min(leftmax[i], rightmax[i]) - arr[i];
        }

        System.out.print(water);
    }
}
