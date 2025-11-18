package belt_practice.Brown;

import java.util.*;

public class KthPrime {
    static class Data{
        int [] arr;
        double num;
        Data(int numerator, int denominator){
            this.arr= new int []{numerator, denominator};
            this.num= (double) numerator/denominator;
        }
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int [n];
        for(int i = 0; i<n; i++){
            arr[i]=in.nextInt();
        }
        int k = in.nextInt();

        int index = 0;
        Data [] hello = new Data[n*n];
        for(int i = 0; i<n; i++){
            for (int j = 0; j < n; j++) {
                if (arr[j] != 0) {
                    hello[index++] = new Data(arr[i], arr[j]);
                }
            }
        }

        Arrays.sort(hello, (a,b) -> Double.compare(a.num, b.num));

        System.out.print(hello[k-1].arr[0] + "/" + hello[k-1].arr[1]);


    }
}
