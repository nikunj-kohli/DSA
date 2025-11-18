package belt_practice.Brown;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Combination_Sum {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=in.nextInt();
        }
        int target = in.nextInt();
        List<List<Integer>> result = new ArrayList<>();
        combo(arr, 0, target, new ArrayList<>(), result);
        System.out.print(result);
    }

    public static void combo(int [] arr, int idx, int target, List<Integer> path, List<List<Integer>> result){

        if(target==0){
            result.add(new ArrayList<>(path));
        }

        if(target<0){
            return;
        }

        for(int i = idx; i<arr.length; i++){
            path.add(arr[i]);
            combo(arr, i, target-arr[i], path, result);
            path.remove(path.size()-1);
        }
    }
}
