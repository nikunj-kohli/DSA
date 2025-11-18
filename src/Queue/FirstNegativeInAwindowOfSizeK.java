package Queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Arrays;
import java.util.Scanner;

public class FirstNegativeInAwindowOfSizeK {
    public static long[] printFirstNegative(long a[], int n, int k) {
        long[] res = new long[n - k + 1];
        Queue<Integer> qt = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (a[i] < 0) {
                qt.add(i);
            }
        }
        for (int i = 0; i < n - k + 1; i++) {
            while (!qt.isEmpty() && qt.peek() < i) {
                qt.remove();
            }
            if (!qt.isEmpty() && qt.peek() <= i + k - 1) {
                res[i] = a[qt.peek()];
            } else {
                res[i] = 0;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[] arr = new long[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextLong();
        }
        int k = sc.nextInt();

        long[] result = printFirstNegative(arr, n, k);
        System.out.println(Arrays.toString(result));
    }
}
