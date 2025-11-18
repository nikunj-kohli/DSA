package belt_practice.Brown;

import java.util.Scanner;

public class Max_Consecutive_3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int [n];
        for(int i = 0; i<n; i++){
            arr[i]=in.nextInt();
        }
        int k = in.nextInt();
        int result = max(arr, k);
        System.out.print(result);
    }

    public static int max(int [] arr, int k){
        int left = 0;
        int maxlength = 0;
        int zeroes = 0;
        int n = arr.length;
        for(int right = 0; right<arr.length; right++){
            if(arr[right]==0){
                zeroes++;
            }

            while(zeroes>k){
                if(arr[left]==0){
                    zeroes--;
                }
                left++;
            }

            maxlength=Math.max(maxlength, right-left+1);
        }
        return maxlength;
    }
}
