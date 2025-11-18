package belt_practice.Brown;

import java.util.HashMap;
import java.util.Scanner;
import java.util.Stack;

public class NextGreatest1  {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int []arr1 = new int[n];
        for (int i = 0; i < n; i++) {
            arr1[i]=in.nextInt();
        }
        int m = in.nextInt();
        int []arr2 = new int[m];
        for (int i = 0; i < m; i++) {
            arr2[i]=in.nextInt();
        }


        Stack<Integer> st = new Stack<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = m-1; i>=0; i--){
            int x = arr2[i];
            while (!st.isEmpty() && x>=st.peek()){
                st.pop();
            }

            if(st.isEmpty()){
                map.put(x, -1);
            }
            else{
                map.put(x, st.peek());
            }

            st.push(x);
        }

        for(int i = 0; i<arr1.length; i++){
            if(map.containsKey(arr1[i])){
                arr1[i]=map.get(arr1[i]);
            }
        }

        for (int i = 0; i < n; i++) {
            System.out.print(arr1[i]+" ");
        }

    }
}
