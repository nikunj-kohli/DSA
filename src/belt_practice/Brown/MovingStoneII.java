package belt_practice.Brown;

import java.util.Arrays;
import java.util.Scanner;

public class MovingStoneII {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=in.nextInt();
        }

        Arrays.sort(arr);

        int as = arr.length;

        int high = Math.max(arr[as-1] - arr[1], arr[as-2] - arr[0]) - (n-2);

        int low = n;
        int i = 0;
        for(int j = 0; j<n; j++){
            while(arr[j]-arr[i]>=n){
                i++;
            }

            int size = j - i + 1;
            if(size==n-1 && arr[j]-arr[i]==n-2){
                low = Math.min(low, 2);
            }

            else {
                low = Math.min(low, n-size);
            }
        }

        System.out.print(low + " " + high);
    }
}
