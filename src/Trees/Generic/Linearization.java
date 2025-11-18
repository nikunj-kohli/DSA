package Trees.Generic;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;

public class Linearization {
    static class Node{
        int data;
        ArrayList<Node> children = new ArrayList<>();
    }

    public static void linearize(Node node){
        for(Node child : node.children){
            linearize(child);
        }

        while (node.children.size()>1){
            Node lc = node.children.remove(node.children.size()-1);
            Node sl = node.children.get(node.children.size()-1);
            Node slt = getTail(sl);
            slt.children.add(lc);
        }
    }

    public static Node getTail(Node node){
        while(node.children.size()==1){
            node = node.children.get(0);
        }
        return node;
    }

    public static void display(Node node){
        String str = node.data + " -> ";
        for( Node child : node.children){
            str+= child.data + ", ";
        }
        System.out.println(str);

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
                Node t= new Node();
                t.data = arr[i];
                if(st.size()>0) st.peek().children.add(t);
                else root = t;
                st.push(t);
            }
        }
        linearize(root);
        display(root);
    }
}
