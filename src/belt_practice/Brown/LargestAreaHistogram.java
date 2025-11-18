package belt_practice.Brown;

import java.util.Scanner;
import java.util.Stack;

public class LargestAreaHistogram {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=in.nextInt();
        }

        int [] ns = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i = n-1; i>=0; i--){
            while (!st.isEmpty() && arr[i]<=arr[st.peek()]){
                st.pop();
            }

            ns[i] = st.isEmpty() ? n : st.peek();

            st.push(i);
        }

        int[]ps = new int [n];
        Stack<Integer> bt = new Stack<>();
        for(int i = 0; i<n; i++){
            while (!bt.isEmpty() && arr[i]<=arr[bt.peek()]){
                bt.pop();
            }

            ps[i] = bt.isEmpty() ? -1 : bt.peek();

            bt.push(i);
        }

        //ns[i] - ps[i] - 1 = width [i]
        //height[i]*width[i]

        int area = 0;
        for (int i = 0; i < n; i++) {
            int width = ns[i] - ps[i] - 1;
            int ans = arr[i] * width;
            area = Math.max(area, ans);
        }

        System.out.print(area);
    }
}
