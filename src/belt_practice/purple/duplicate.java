package belt_practice.purple;

import java.util.Scanner;

public class duplicate {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int[n];

        for (int i = 0; i<n; i++){
            arr[i]=in.nextInt();
        }

        int newsize =  n;

        for (int i = 0; i<newsize; i++){
            for (int j = i+1; j<newsize; j++){
                if (arr[i]==arr[j]){

                    for(int k = j; k<newsize-1; k++){
                        arr[k]=arr[k+1];
                    }
                    newsize--;
                    j--;
                }
            }
        }

        for (int i = 0; i<newsize; i++){
            System.out.print(arr[i]+" ");
        }
    }
}
