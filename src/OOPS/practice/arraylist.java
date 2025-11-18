package OOPS;

import java.util.ArrayList;
import java.util.Arrays;

public class arraylist {

    public class Arraylist{
        int [] arr = new int [3];
        int idx = 0;
        int size = 0;

        public void add(int ele){
            if(size==arr.length){
                int [] brr = Arrays.copyOf(arr, arr.length);
//                arr = new int [brr.length];
//                arr = Arrays.copyOf(brr, brr.length);
                arr =brr;
            }
            arr[idx]=ele;
            idx++;
            size++;
        }
    }
    public static void main(String[] args) {
        ArrayList arr = new ArrayList();
        arr.add(1);
        arr.add(5);
        System.out.print(arr.size());
    }
}
