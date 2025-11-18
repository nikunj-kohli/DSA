package belt_practice.purple;

import java.util.Scanner;

public class splitting {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int num1 = in.nextInt();
        int [] arr = new int[num1];
        int num2 = in.nextInt();

        for (int i = 0; i<num1; i++){
            arr[i]=in.nextInt();
        }

        int [] above = new int[num1];
        int [] down = new int[num1];

        int abovee = 0;
        int downn = 0;

        for (int i = 0; i<num1; i++){

            if (arr[i]>num2){
                above[abovee++]+=arr[i];
            }

            else {
                down[downn++]+=arr[i];
            }

        }

        for (int i = 0; i<abovee; i++){
            System.out.print(above[i]+" ");
        }

        System.out.println();

        for (int i = 0; i<downn; i++){
            System.out.print(down[i]+" ");
        }

        System.out.println();
    }
}
