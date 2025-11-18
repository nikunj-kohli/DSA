package Trees.Generic;
import java.util.*;
public class Symmetric {
    static class Node{
        int data;
        ArrayList<Node> children = new ArrayList<>();
    }

    public static Node input(int [] arr){
        Node root = null;
        Stack<Node> st = new Stack<>();
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==-1) st.pop();
            else{
                Node t = new Node();
                t.data = arr[i];
                if(st.size()>0) st.peek().children.add(t);
                else root = t;
                st.push(t);
            }
        }
        return root;
    }

    public static boolean areMirror(Node node1, Node node2){
        if(node1.children.size()!=node2.children.size()) return false;

        for (int i = 0; i < node1.children.size(); i++) {
            int j = node1.children.size()-1-i;
            Node c1 = node1.children.get(i);
            Node c2 = node2.children.get(j);

            if(!areMirror(c1, c2)) return false;
        }

        return true;
    }

    public static boolean issymmetric(Node node){
        return (areMirror(node, node));
    }


    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }

        Node root = input(arr);
        System.out.print(issymmetric(root));
    }
}
