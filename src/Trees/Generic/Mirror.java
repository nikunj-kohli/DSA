package Trees.Generic;

import java.util.*;

public class Mirror {
    static class Node{
        int data;
        ArrayList<Node> children = new ArrayList<>();
    }

    public static void mirror(Node node){
        for(Node child : node.children){
            mirror(child);
        }
        Collections.reverse(node.children);
    }

    public static void display(Node node){
        System.out.print(node.data + " ");
        for(Node child : node.children){
            display(child);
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
                else root = t;
                st.push(t);
            }
        }

        mirror(root);
        display(root);
    }
}
