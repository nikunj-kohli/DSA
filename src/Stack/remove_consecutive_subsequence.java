package Stack;

import java.util.Scanner;
import java.util.Stack;

//if 1 2 3 4 5 6 6 7 2 4 is an array
// so their will be multiple subsequence like 1 2 3, 1 2, 4 5 6, etc
public class remove_consecutive_subsequence {

    public static int[] remove(int[] arr) {
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < n; i++) {
            if (st.isEmpty() || st.peek()!=arr[i]) {
                st.push(arr[i]);
            }

            else if (st.peek() == arr[i]) {
                if ( i == n-1 || arr[i] != arr[i + 1]) {
                    st.pop();
                }
            }
        }

        int [] result = new int[st.size()];
        for(int i = result.length-1; i>=0; i--){
            result[i]=st.pop();
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int[n];
        for(int i = 0; i<n; i++){
            arr[i]=in.nextInt();
        }
        int [] res = remove(arr);
        for(int i = 0; i<res.length; i++){
            System.out.print(res[i]+" ");
        }
    }
}
