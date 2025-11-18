package Queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class reverseAqueue {
    public static void main(String[] args) {
        Queue<Integer> qt = new LinkedList<>();
        qt.add(7);
        qt.add(1);
        qt.add(3);
        qt.add(6);
        System.out.println(qt);
        Stack<Integer> st = new Stack<>();
        while(qt.size()>0){
            st.push(qt.remove());
        }

        while(st.size()>0){
            qt.add(st.pop());
        }
        System.out.println(qt);
    }
}
