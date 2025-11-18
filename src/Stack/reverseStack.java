package Stack;

import java.util.Stack;

public class reverseStack {

    public static void putAtbottom(Stack<Integer> st, int element){
        if(st.size()==0){
            st.push(element);
            return;
        }
        int top = st.pop();
        putAtbottom(st, top);
        st.push(top);
    }

    public static void reverse(Stack<Integer> st){
        if(st.size()==1) return;
        int top = st.pop();
        reverse(st);
        putAtbottom(st, top);
    }

    public static void main(String[] args) {



        //Iterative
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(8);
        st.push(7);
        st.push(9);
        st.push(5);
        st.push(3);
        System.out.print(st);
        reverse(st);
        System.out.println();
        System.out.print(st);
//
//        Stack<Integer> rt = new Stack<>();
//        while(st.size()>0){
//            rt.push(st.pop());
//        }
//        System.out.print(rt);
//
//
//        Stack<Integer> vt = new Stack<>();
//        while(rt.size()>0){
//            vt.push(rt.pop());
//        }
//        System.out.print(vt);
//
//        while(vt.size()>0){
//            st.push(vt.pop());
//        }
//
//        System.out.print(st);





        //Recursive


    }
}
