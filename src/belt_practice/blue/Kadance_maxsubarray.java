package belt_practice.blue;

import java.util.Scanner;

public class Kadance_maxsubarray {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int [n];
        for(int i = 0; i<n; i++){
            arr[i]=in.nextInt();
        }

        int maxsum = Integer.MIN_VALUE;
        int current = 0;

        for(int i = 0; i<n; i++){
            current+=arr[i];
            if(current>maxsum){
                maxsum=current;
            }
            if(current<0){
                current=0;
            }
        }
        System.out.print(maxsum);
    }
}
