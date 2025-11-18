package Queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Reorder_Queue_1stwith2nd {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);
        q.add(7);
        q.add(8);
        q.add(9);
        q.add(10);
        System.out.print(q);
        Stack<Integer> st = new Stack<>();

        int halfsize = q.size()/2;
        for(int i = 1; i<=halfsize; i++){
            st.push(q.remove());
        }

        while(st.size()>0){
            q.add(st.pop());
        }

        for(int i = 1; i<=halfsize; i++){
            st.push(q.remove());
        }

        for(int i = 1; i<=halfsize; i++){
            q.add(st.pop());
            q.add(q.remove());
        }


        while(q.size()>0){
            st.push(q.remove());
        }

        while(st.size()>0){
            q.add(st.pop());
        }
        System.out.println();
        System.out.print(q);



    }
}
