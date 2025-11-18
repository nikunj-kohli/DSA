package belt_practice.Brown;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class BeautifulSubset {
    static int count = 0;
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int [n];
        for (int i = 0; i < n; i++) {
            arr[i]=in.nextInt();
        }
        int k = in.nextInt();
        Arrays.sort(arr);

        HashMap<Integer, Integer> map = new HashMap<>();
        backtrack(arr, 0, k, map);
        System.out.print(count);
    }

    public static void backtrack(int []arr, int idx, int k, Map<Integer, Integer> map){
        if(idx==arr.length){
            if(!map.isEmpty()){
                count++;
            }
            return;
        }

        backtrack(arr, idx+1, k, map);
        int num = arr[idx];

        if(!map.containsKey(num-k)){
            //add 2 parts
            if(!map.containsKey(num)){
                map.put(num, 1);
            }
            else{
                map.put(num, map.get(num)+1);
            }


            //backtrack
            backtrack(arr, idx+1, k, map);

            //remove 2 parts
            map.put(num, map.get(num)-1);
            if(map.get(num)==0){
                map.remove(num);
            }
        }
    }
}
