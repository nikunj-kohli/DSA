package belt_practice.Brown;

import java.util.Scanner;

public class LongestIncreasingSubsequence {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=in.nextInt();
        }

        int len = 0;
        int [] sub = new int[n];

        for(int num : arr){
            int low = 0;
            int high = len - 1;
            while(low<=high){
                int mid = low + ((high-low)/2);
                if(sub[mid]<num){
                    low = mid+1;
                }
                else{
                    high=mid-1;
                }
            }

            sub[low]=num;
            if(low==len){
                len++;
            }
        }

        System.out.print(len);
    }
}
