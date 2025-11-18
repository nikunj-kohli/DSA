package belt_practice.Brown;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Subsets {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int[n];
        for(int i = 0; i<n; i++){
            arr[i]=in.nextInt();
        }
        List<List<Integer>> result = new ArrayList<>();
        sub(arr, 0, result, new ArrayList<>());
        System.out.print(result);


    }
    public static void sub(int [] arr, int idx, List<List<Integer>> result, List<Integer> current){
        if(idx==arr.length){
            result.add(new ArrayList<>(current));
            return;
        }

        sub(arr, idx+1, result, current);
        current.add(arr[idx]);
        sub(arr, idx+1, result, current);
        current.remove(current.size()-1);
    }
}
