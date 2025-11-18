package Trees.Generic;
import java.util.*;
public class Ceil_Floor {

    static int ceil = Integer.MIN_VALUE;
    static int floor = Integer.MAX_VALUE;

    static class Node{
        int data;
        ArrayList<Node> children = new ArrayList<>();
    }

    public static void func(Node node, int data){
        if(node.data < data){
            ceil = Math.max(ceil, node.data);
        }

        if(node.data > data){
            floor = Math.min(floor, node.data);
        }

        for (Node child : node.children){
            func(child, data);
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }
        int data = in.nextInt();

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

        func(root, data);
        System.out.print(ceil + " " + floor);
    }
}
