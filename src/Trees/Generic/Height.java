package Trees.Generic;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;

public class Height {
    static class Node{
        int data;
        ArrayList<Node>children = new ArrayList<>();
    }

    public static int height(Node node){
        int ht = -1; //edges, for nodes ht = 0;
        for(Node child : node.children){
            int cht = height(child);
            ht = Math.max(ht, cht);
        }
        ht+=1;
        return ht;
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
                else root = t;
                st.push(t);
            }
        }
        System.out.print(height(root));
    }
}
