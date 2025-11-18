package belt_practice.blue;

import java.util.Scanner;

public class flowerbed {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }
        boolean result = flower(arr, m, n);
        System.out.print(result);
    }
        public static boolean flower(int [] arr, int m, int n) {

        if(m==0){
            return true;
        }
            for (int i = 0; i < n; i++) {
                if (arr[i] == 0 && (i == 0 || arr[i - 1] == 0) && (i == arr.length - 1 || arr[i + 1] == 0)) {
                    arr[i] = 1;
                    m--;
                    if (m == 0) {
                        return true;
                    }

                }
            }
            return false;
        }

}
