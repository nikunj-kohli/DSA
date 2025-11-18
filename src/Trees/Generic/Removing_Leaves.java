package Trees.Generic;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;

public class Removing_Leaves {
    static class Node{
        int data;
        ArrayList<Node> children = new ArrayList<>();
    }

    public static void remove(Node node){
        for(int i = node.children.size()-1; i>=0; i--){
            Node child = node.children.get(i);
            if(child.children.size()==0){
                node.children.remove(child);
            }
        }

        for(Node child : node.children){
            remove(child);
        }

    }

    public static void display(Node node){
        //remove in pre order, in post order it will also remove those nodes which used to have child
        String str = node.data + " -> ";
        for(Node child : node.children){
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

        remove(root);
        display(root);


    }
}
