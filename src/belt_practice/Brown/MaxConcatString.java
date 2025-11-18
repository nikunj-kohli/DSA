package belt_practice.Brown;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class MaxConcatString {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        in.nextLine();
        String [] arr = new String[n];
        for(int i = 0; i<n; i++){
            arr[i]=in.nextLine();
        }

        System.out.print(max(arr, 0, ""));
    }

    public static int max (String [] arr, int idx, String current){
        //base case
        if(idx==arr.length){
            return current.length();
        }

        // 1 make idx go to end
        int maxlength = max(arr, idx+1, current);

        // 2 add the last string "ue"
        String str = current + arr[idx];

        //3 check if it's unique
        if(isUnique(str)){
            maxlength = Math.max(maxlength, max(arr, idx+1, str));
        }
        return maxlength;

    }


    public static boolean isUnique(String str){
        HashSet<Character> set = new HashSet<>();
        for(char ch : str.toCharArray()){
            if(set.contains(ch)){
                return false;
            }

            set.add(ch);
        }
        return true;
    }
}
