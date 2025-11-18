package Trees.Generic;

import com.sun.source.tree.Tree;

import java.util.*;

public class Level_Order_Linewise {
    static class Node{
        int data;
        ArrayList<Node> children = new ArrayList<>();
    }

    public static void DloL(Node root){
        Queue<Node> q = new ArrayDeque<>();
        Queue<Node> cq = new ArrayDeque<>();
        q.add(root);

        while(q.size()>0){
            Node a = q.remove();
            System.out.print(a.data+" ");

            for(Node child : a.children){
                cq.add(child);
            }

            if(q.size()==0){
                q = cq;
                cq = new ArrayDeque<>();
                System.out.println();
            }
        }



    }

    public static void main(String[] args) throws Exception {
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
                else root = t;
                st.push(t);
            }
        }

        DloL(root); //DloL Display Level Order Linewise

    }
}

//INPUT : 12
//        10 20 -1 30 50 -1 60 -1 -1 40 -1 -1
//OUTPUT: 10
//        20 30 40
//        50 60


//24
//        10 20 50 -1 60 -1 -1 30 70 -1 80 110 -1 120 -1 -1 90 -1 -1 40 100 -1 -1 -1
//        10
//        20 30 40
//        50 60 70 80 90 100
//        110 120


