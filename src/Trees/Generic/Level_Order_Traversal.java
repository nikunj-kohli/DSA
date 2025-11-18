package Trees.Generic;

import java.util.*;

public class Level_Order_Traversal {

    static class Node{
        int data;
        ArrayList<Node> children = new ArrayList<>();
    }

    public static void Dlot(Node node){
        Queue<Node> qt = new ArrayDeque<>();
        qt.add(node);

        while(qt.size()>0){
            node = qt.remove();
            System.out.print(node.data+ " ");

            for(Node child : node.children){
                qt.add(child);
            }
        }
        System.out.print(".");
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

            else {
                Node t = new Node();
                t.data = arr[i];

                if(st.size()>0) st.peek().children.add(t);
                else root = t;
                st.push(t);
            }
        }

        Dlot(root); //Display Level Order Traversal

    }
}

//INPUT : 12
//        10 20 -1 30 50 -1 60 -1 -1 40 -1 -1
//OUTPUT: 10 20 30 40 50 60 .
