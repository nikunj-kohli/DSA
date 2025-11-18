package belt_practice.purple;

import java.util.Scanner;

public class suffixANDprefix_sum {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int num = in.nextInt();
        int [] arr = new int [num];

        for (int i = 0; i<num; i++){
            arr[i]=in.nextInt();
        }


        int suffixsum = 0;
        for (int i = num-1; i>=0; i--){
            suffixsum += arr[i];
            arr[i]=suffixsum;
        }


//        int prefixsum = 0;
//        for (int i = 0; i<num; i++){
//            prefixsum+= arr[i];
//            arr[i]=prefixsum;
//        }

        for (int i = 0; i<num; i++){
            System.out.print(arr[i]+ " ");
        }
    }
}
