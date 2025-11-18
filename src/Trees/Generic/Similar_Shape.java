package Trees.Generic;
import java.util.*;
public class Similar_Shape {
    static class Node{
        int data;
        ArrayList<Node> children = new ArrayList<>();
    }

    public static Node input(int[]arr){
        Node root = null;
        Stack<Node> st = new Stack<>();
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==-1) st.pop();
            else{
                Node t= new Node();
                t.data = arr[i];
                if(st.size()>0) st.peek().children.add(t);
                else root = t;
                st.push(t);
            }
        }
        return root;
    }

    public static boolean similar(Node node1, Node node2){
        if(node1.children.size()!=node2.children.size()) return false;

        for (int i = 0; i < node1.children.size(); i++) {
            Node c1 = node1.children.get(i);
            Node c2 = node2.children.get(i);

            if(!similar(c1, c2)) return false;
        }
        return true;
    }

    public static Node getTail(Node node){
        while(node.children.size()==1){
            node = node.children.get(0);
        }
        return node;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr1 = new int[n];
        for (int i = 0; i < n; i++) {
            arr1[i] = in.nextInt();
        }

        int m = in.nextInt();
        int [] arr2 = new int[n];
        for (int i = 0; i < n; i++) {
            arr2[i] = in.nextInt();
        }

        Node root1 = input(arr1);
        Node root2 = input(arr2);

        System.out.print(similar(root1, root2));
    }
}
