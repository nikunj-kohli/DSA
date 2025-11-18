package Trees.Generic;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;

public class Traversal {
    static class Node {
        int data;
        ArrayList<Node> children = new ArrayList<>();
    }

    public static void traversal(Node node){
        //area 1, while going deep in the recursion
        System.out.println("Node Pre " + node.data); //euler left
        for(Node child : node.children){
            System.out.println("Edge Pre "+ node.data + "-->" + child.data);
            traversal(child);
            System.out.println("Edge Post " + node.data + "-->" + child.data);
        }

        //area 2, while coming out of recursion
        System.out.println("Node Post " + node.data);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }

        Node root = null;
        Stack<Node> st = new Stack<>();
        for (int i = 0; i < n; i++) {
            if (arr[i] == -1) st.pop();

            else{
                Node t = new Node();
                t.data = arr[i];
                if(st.size()>0) st.peek().children.add(t);
                else root=t;
                st.push(t);
            }
        }
        traversal(root);
    }
}
