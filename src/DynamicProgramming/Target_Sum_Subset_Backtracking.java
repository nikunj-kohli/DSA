package DynamicProgramming;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Target_Sum_Subset_Backtracking {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=in.nextInt();
        }
        int target = in.nextInt();

        boolean yes = backtrack(arr, 0, new ArrayList<>(), target);
        System.out.print(yes);
    }

    public static boolean backtrack(int[]arr, int index, List<Integer> current, int target){
        if(index==arr.length){
            int sum = 0;
            for(int n : current){
                sum+=n;
            }
            if(sum==target) return true;
            return false;
        }

        if(backtrack(arr, index+1, current, target)) return true;
        current.add(arr[index]);
        if(backtrack(arr, index+1, current, target)) return true;
        current.remove(current.size()-1);
        return false;
    }
}
