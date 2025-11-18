package Stack;

import java.util.Scanner;
import java.util.Stack;

public class nextGreatestElement {

    public static int[] great(int[]arr){
        int n = arr.length;
        int[]res=new int[n];
        Stack<Integer> st = new Stack<>();

        for(int i = n -1; i>=0; i--){
            while (!st.isEmpty() && st.peek()<=arr[i]){
                st.pop();
            }
            res[i]=st.isEmpty() ? -1 : st.peek();
            st.push(arr[i]);
        }
        return res;


    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int [n];
        for(int i = 0; i<n; i++){
            arr[i]=in.nextInt();
        }

        int [] res = great(arr);


//        int [] res = new int[n];

//        for(int i = 0; i<n; i++){
//            res[i]=-1;
//            for(int j = i+1; j<n; j++){
//                if(arr[j]>arr[i]){
//                    res[i]=arr[j];
//                    break;
//                }
//            }
//        }


        //too much tc, On2

        for(int i = 0; i<res.length; i++){
            System.out.print(res[i]+" ");
        }
    }
}


