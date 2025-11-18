package Greedy;

import java.util.Arrays;
import java.util.Scanner;

class Job {
    int deadline, profit;
    Job(int deadline, int profit){
        this.deadline = deadline;
        this.profit = profit;
    }
}

public class JobSequencing {

    public static int Jobbing(int[] deadline, int[] profit) {
        int n = deadline.length;
        Job[] arr = new Job[n];

        for (int i = 0; i < n; i++) {
            arr[i] = new Job(deadline[i], profit[i]);
        }

        // Sort by profit descending (fixing this)
        Arrays.sort(arr, (a, b) -> b.profit - a.profit);

        // Get max deadline to know how many time slots we have
        int maxDeadline = 0;
        for (int i = 0; i < n; i++) {
            maxDeadline = Math.max(maxDeadline, arr[i].deadline);
        }

        boolean[] slot = new boolean[maxDeadline + 1]; // slot[0] unused
        int maxProfit = 0;

        for (int i = 0; i < n; i++) {
            // Try to place the job at latest possible free slot before its deadline
            for (int j = arr[i].deadline; j > 0; j--) {
                if (!slot[j]) {
                    slot[j] = true;
                    maxProfit += arr[i].profit;
                    break;
                }
            }
        }

        return maxProfit;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] deadline = new int[n];
        int[] profit = new int[n];

        for (int i = 0; i < n; i++) {
            deadline[i] = in.nextInt();
            profit[i] = in.nextInt();
        }

        int result = Jobbing(deadline, profit);
        System.out.println("Maximum Profit: " + result);
    }
}
