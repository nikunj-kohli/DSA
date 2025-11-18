package Trees.Generic;

import java.util.*;

public class Level_Order_Linewise_ZigZag {
    static class Node{
        int data;
        ArrayList<Node> children = new ArrayList<>();
    }

    public static void DloLZ(Node node){
        Stack<Node> st = new Stack<>();
        Stack<Node> ct = new Stack<>();
        st.push(node);
        int level = 1;
        while (st.size()>0){
            Node a = st.pop();
            System.out.print(a.data+" ");

            if(level%2==1) {
                for (Node child : a.children) {
                    ct.push(child);
                }
            }

            else {
                for (int i = a.children.size()-1; i>=0; i--){
                    Node child = a.children.get(i);
                    ct.push(child);
                }
            }


            if(st.size()==0){
                st=ct;
                ct=new Stack<>();
                level++;
                System.out.println();
            }
        }
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }

        Node root = null;
        Stack<Node> st = new Stack<>();
        for (int i = 0; i < n; i++) {
            if(arr[i]==-1) st.pop();
            else{
                Node t = new Node();
                t.data = arr[i];
                if(st.size()>0) st.peek().children.add(t);
                else root=t;
                st.push(t);
            }
        }
        DloLZ(root); //DloLZ Display Level Order Linewise ZigZag
    }
}

//24
//        10 20 50 -1 60 -1 -1 30 70 -1 80 110 -1 120 -1 -1 90 -1 -1 40 100 -1 -1 -1
//        10
//        40 30 20
//        50 60 70 80 90 100
//        120 110
