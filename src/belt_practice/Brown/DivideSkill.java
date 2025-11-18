package belt_practice.Brown;

import java.util.*;

public class DivideSkill {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int[n];
        for(int i = 0; i<arr.length; i++){
            arr[i]=in.nextInt();
        }
        Arrays.sort(arr);
        long op = 0;
        int valid = arr[0]+arr[n-1];
        int l = 0;
        int r = n-1;

        for(int i = 0; i<n/2; i++){
            if(arr[l]+arr[r]!=valid){
                System.out.print(-1);
                return;
            }
            op += (long) arr[l]*arr[r];
            l++;
            r--;
        }
        System.out.print(op);
    }
}
