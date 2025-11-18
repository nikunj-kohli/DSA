package belt_practice.purple;

import java.util.Scanner;

public class changing_pairs {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int k = in.nextInt();
        int [] arr = new int [n];

        for (int i = 0; i<n; i++) {
            arr[i]=in.nextInt();
        }


        //setting up the pointers
        for (int i = 0; i<n; i+=k){
            int start = i;
            int end = Math.min(i+k-1, n-1);

            //reversing them

            while (start<end){
                int temp = arr[start];
                arr[start]=arr[end];
                arr[end]=temp;
                start++;
                end--;
            }

        }

        for (int i = 0; i<n; i++){
            System.out.print(arr[i]+" ");
        }
    }
}
