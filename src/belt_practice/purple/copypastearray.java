package belt_practice.purple;

import java.util.Scanner;

public class copypastearray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read the size of the array
        int n = sc.nextInt();

        // Initialize the arrays
        int[] originalArray = new int[n];
        int[] copiedArray = new int[n];

        // Read the elements of the original array
        for (int i = 0; i < n; i++) {
            originalArray[i] = sc.nextInt();
        }

        // Copy elements to the new array using a loop
        for (int i = 0; i < n; i++) {
            copiedArray[i] = originalArray[i];
        }

        // Print the copied array
        for (int i = 0; i < n; i++) {
            System.out.print(copiedArray[i] + " ");
        }

        sc.close();
    }
}

