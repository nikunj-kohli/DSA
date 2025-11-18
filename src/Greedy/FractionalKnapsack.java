package Greedy;

import java.util.Arrays;
import java.util.Scanner;

public class FractionalKnapsack {
    static class fractional{
        int value, weight;
        fractional(int value, int weight){
            this.value=value;
            this.weight=weight;
        }
    }


    public static double knapsack(int[][]fraction, int weight){
        int n = fraction.length;
        fractional[]arr = new fractional[n];
        for(int i = 0; i<n; i++){
            arr[i]= new fractional(fraction[i][0], fraction[i][1]);
        }

        Arrays.sort(arr, (a,b)->{
            double r1 = (double) a.value/a.weight;
            double r2 = (double) b.value/b.weight;

            return Double.compare(r2, r1);
        });

        double total = 0;

        for(int i = 0; i<n; i++){
            if(arr[i].weight<weight){
                total+=arr[i].value;
                weight=weight-arr[i].weight;
            }

            else{
                total+=(double)(arr[i].value*weight) / arr[i].weight;
            }
        }

        return total;

    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [][] arr = new int[n][2];
        for (int i = 0; i < n; i++) {
            arr[i][0]=in.nextInt();
            arr[i][1]=in.nextInt();
        }
        int weight = in.nextInt();

        double result = knapsack(arr, weight);
        System.out.print(result);
    }
}
