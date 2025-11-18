package belt_practice.Brown;

import java.util.Arrays;
import java.util.Scanner;

public class MaxGreateness {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int [n];
        for (int i = 0; i < n; i++) {
            arr[i]=in.nextInt();
        }

        Arrays.sort(arr);

        int i = 0;
        int j = 0;
        int count = 0;

        while(arr.length>j && arr.length>i){
            if(arr[j]>arr[i]){
                count++;
                i++;
            }
            j++;
        }

        System.out.print(count);
    }
}
