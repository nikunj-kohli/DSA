package belt_practice.purple;

import java.util.Scanner;

public class secondlargest {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] arr = new int [n];
        for(int i = 0; i<n; i++){
            arr[i]=in.nextInt();
        }

        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for(int i = 0; i<n; i++){
            if(arr[i]>first){
                second=first;
                first=arr[i];
            }
            else if (arr[i]>second && arr[i]!=first){
                second=arr[i];
            }
        }
        System.out.print(second);
    }
}
