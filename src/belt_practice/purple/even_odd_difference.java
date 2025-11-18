package belt_practice.purple;

import java.util.Scanner;

public class even_odd_difference {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int [n];

        for (int i = 0; i<n; i++){
            arr[i]=in.nextInt();
        }


        int [] even = new int [n];
        int [] odd = new int [n];

        int evencount = 0;
        int oddcount = 0;

        int evensum = 0;
        int oddsum = 0;

        for (int i = 0; i<n; i++){
            if (arr[i]%2==0){
                even[evencount++]=arr[i];
                evensum+=arr[i];
            }
            else {
                odd[oddcount++]=arr[i];
                oddsum+=arr[i];
            }
        }

        for (int i = 0; i<evencount; i++){
            System.out.print(even[i] + " ");
        }

        System.out.println();



        for (int i = 0; i<oddcount; i++){
            System.out.print(odd[i] + " ");
        }

        System.out.println();

        System.out.print(evensum-oddsum);
    }
}
