package belt_practice.Brown;

import java.util.*;

public class Boats {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=in.nextInt();
        }
        int limit = in.nextInt();

        Arrays.sort(arr);
        int l = 0;
        int r = arr.length-1;
        int sum = 0;
        int count = 0;
        while(l<=r){
            sum += arr[l] + arr[r];

            if(l==r){
                count++;
                break;
            }

            if(sum>limit){
                r--;
                count++;
            }

            if(sum<=limit){
                l++;
                r--;
                count++;
            }
            sum = 0;

        }

        System.out.print(count);

    }
}
