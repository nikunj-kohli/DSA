package Trees.Binary;

import java.io.*;
import java.util.*;

public class K_levels_down {
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data, Node left, Node right){
            this.data = data;
            this.left = left;
            this.right = right;
        }
    }

    public static class Pair{
        Node node;
        int state;
        Pair(Node node, int state){
            this.node = node;
            this.state = state;
        }
    }

    public static Node construct(Integer [] arr){
        if(arr.length==0 || arr[0] == null) return null;

        Node root = new Node(arr[0], null, null);
        Stack<Pair> st = new Stack<>();
        st.push(new Pair(root, 1));
        int idx = 0;

        while (!st.isEmpty()) {
            Pair top = st.peek();

            if (top.state == 1) {
                idx++;
                if (idx < arr.length && arr[idx] != null) {
                    Node ln = new Node(arr[idx], null, null);
                    top.node.left = ln;
                    st.push(new Pair(ln, 1));
                }
                top.state++;
            }
            else if (top.state == 2) {
                idx++;
                if (idx < arr.length && arr[idx] != null) {
                    Node rn = new Node(arr[idx], null, null);
                    top.node.right = rn;
                    st.push(new Pair(rn, 1));
                }
                top.state++;
            }
            else {
                st.pop();
            }
        }
        return root;
    }

    public static void kt(Node node, int k){
        if(node==null || k<0) return;
        if(k==0) System.out.println(node.data);
        kt(node.left, k-1);
        kt(node.right, k-1);
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // Read number of nodes
        int n = Integer.parseInt(br.readLine());

        // Read tree nodes (level-order) - all in one line
        Integer[] arr = new Integer[n];
        String[] values = br.readLine().split(" ");
        for (int i = 0; i < n; i++) {
            if (i < values.length && !values[i].equals("null")) {
                arr[i] = Integer.parseInt(values[i]);
            } else {
                arr[i] = null;
            }
        }

        // Now read k
        int k = Integer.parseInt(br.readLine());

        Node root = construct(arr);
        kt(root, k);
    }
}
