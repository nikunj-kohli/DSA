package belt_practice.purple;

import java.util.Scanner;

public class rotating_by_d {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int d = in.nextInt();
        int [] arr = new int[n];

        for (int i = 0; i<n; i++){
            arr[i]=in.nextInt();
        }

        d = d%n;


        int [] result = new int[n];
        int hello = 0;

        for (int i = n-d; i<n; i++){
            result[hello++]=arr[i];
        }

        for (int i = 0; i<n-d; i++){
            result[hello++]=arr[i];
        }


        for (int i = 0; i<n; i++){
            System.out.print(result[i]+ " ");
        }
    }
}