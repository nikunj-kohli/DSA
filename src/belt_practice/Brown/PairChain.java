package belt_practice.Brown;

import java.util.*;

public class PairChain {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[][] pairs = new int[n][2];
        for (int i = 0; i < n; i++) {
            pairs[i][0] = in.nextInt();
            pairs[i][1] = in.nextInt();
        }

        mergeSort(pairs, 0, n - 1); // Sort using merge sort by second element

        int current = Integer.MIN_VALUE;
        int count = 0;

        for (int[] p : pairs) {
            if (p[0] > current) {
                count++;
                current = p[1];
            }
        }

        System.out.print(count);
    }

    public static void mergeSort(int[][] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    public static void merge(int[][] arr, int left, int mid, int right) {
        int[][] temp = new int[right - left + 1][2];
        int i = left, j = mid + 1, k = 0;

        while (i <= mid && j <= right) {
            if (arr[i][1] <= arr[j][1]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        while (i <= mid) temp[k++] = arr[i++];
        while (j <= right) temp[k++] = arr[j++];

        // Copy back to original array
        for (int l = 0; l < temp.length; l++) {
            arr[left + l] = temp[l];
        }
    }
}
