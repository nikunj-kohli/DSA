package Trees.Generic;

import java.util.*;

public class Level_Order_Linewise_ZigZag_2nd_Approach {
    static class Node{
        int data;
        ArrayList<Node> children = new ArrayList<>();
        Node(){

        }
        Node(int data){
            this.data = data;
        }
    }

    public static void lolz(Node node){
        Queue<Node> qt = new ArrayDeque<>();
        qt.add(node);
        qt.add(new Node(-1));

        while (qt.size()>0){
            node = qt.remove();
            if(node.data!=-1){
                System.out.print(node.data+" ");

                for (Node child : node.children){
                    qt.add(child);
                }
            }

            else{
                if(qt.size()>0){
                    qt.add(new Node(-1));
                    System.out.println();
                }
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
            else {
                Node t = new Node();
                t.data = arr[i];
                if(st.size()>0) st.peek().children.add(t);
                else root = t;
                st.push(t);
            }
        }
        lolz(root);
    }
}
