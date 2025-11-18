package sorting;

import java.util.*;

public class merge_sorting {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int [n];
        for (int i = 0; i < n; i++) {
            arr[i]=in.nextInt();
        }

        mergesort(arr, 0, arr.length-1);
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i]+" ");
        }


    }

    public static void mergesort(int [] arr, int left, int right){
        if(left<right){
            int mid = left + (right-left)/2;
            mergesort(arr, left, mid);
            mergesort(arr, mid+1, right);
            merge(arr, left, right, mid);


        }
    }

    public static void merge(int [] arr, int left, int right, int mid){
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int [] leftarray = new int[n1];
        int [] rightarray = new int[n2];

        for (int i = 0; i < n1; i++) {
            leftarray[i] = arr[left+i];
        }

        for (int i = 0; i<n2; i++){
            rightarray[i] = arr[mid+1+i];
        }

        int i = 0, j = 0, k = left;

        while(i<n1 && j<n2){
            if(leftarray[i]<=rightarray[j]){
                arr[k++] = leftarray[i++];
            }

            else if(leftarray[i]>rightarray[j]){
                arr[k++]=rightarray[j++];
            }
        }

        while(i<n1){
            arr[k++] = leftarray[i++];
        }
        while(j<n2){
            arr[k++] = rightarray[j++];
        }
    }
}