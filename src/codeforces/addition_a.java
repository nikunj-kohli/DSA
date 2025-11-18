package codeforces;
// 260 A

import java.util.Scanner;

public class addition_a {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt(); // starting number
        int b = in.nextInt(); // divisor
        int c = in.nextInt(); // number of digits to add

        int n = a;
        boolean found = false;

        // Step 1: Try to append one digit to make divisible by b
        for (int i = 0; i <= 9; i++) {
            int temp = n * 10 + i;
            if (temp % b == 0) {
                n = temp;
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println(-1);
            return;
        }

        // Step 2: Add (c - 1) zeroes
        StringBuilder result = new StringBuilder();
        result.append(n);
        for (int i = 1; i < c; i++) {
            result.append("0");
        }

        System.out.println(result.toString());
    }
}
