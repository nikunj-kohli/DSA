package sorting;

import java.util.Scanner;

public class selection_sort {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int[n];

        for(int i = 0; i<n; i++){
            arr[i]=in.nextInt();
        }

        for (int i = 0; i<n-1; i++){
            int smallest = i;

            for (int j = i +1; j<n; j++){
                if (arr[smallest]>arr[j]){
                    smallest=j;
                }
            }
            int temp = arr[smallest];
            arr[smallest]=arr[i];
            arr[i]=temp;
        }

        for (int i = 0; i<n; i++){
            System.out.print(arr[i]+" ");
        }
    }
}
