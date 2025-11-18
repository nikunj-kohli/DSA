    package belt_practice.purple;

import java.util.Scanner;

public class twoSUM {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int num = in.nextInt();
        int [] arr = new int[num];
        for (int i = 0; i<num; i++){
            arr[i]=in.nextInt();
        }
        int target = in.nextInt();



        for (int i = 0; i<num; i++){
            for (int j = i + 1; j<num; j++){
                if(arr[i]+arr[j]==target){
                    System.out.print(i +" "+j);
                }
            }
        }
    }
}
