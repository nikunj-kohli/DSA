package belt_practice.purple;

import java.util.Scanner;

public class power {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double x = in.nextDouble();
        int n = in.nextInt();
        double result = 1.0;

        if (n>=0) {
            for (int i = 0; i<n; i++){
                result *= x;
            }
        }

        else {  
            for (int i = 0; i<-n; i++){
                result *= x;
            }
            result = 1.0/result;
        }

        System.out.printf("%.2f\n", result);
    }
}
