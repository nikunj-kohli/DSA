package belt_practice.Brown;

import java.util.HashMap;
import java.util.*;

public class MaxNumbersOfK {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=in.nextInt();
        }
        int target = in.nextInt();

        HashMap<Integer, Integer> freq = new HashMap<>();
        int count = 0;
        for(int a : arr){
            int complement = target - a;

            if(freq.containsKey(complement) && freq.get(complement)>0){
                count++;
                freq.put(complement, freq.get(complement)-1);
            }

            else{
                if(freq.containsKey(complement)){
                    freq.put(a, freq.get(complement)+1);
                }
                else{
                    freq.put(a, 1);
                }
            }

        }
            System.out.print(count);
    }
}
