package Trees.Binary;

import java.util.Scanner;
import java.util.Stack;
// 20
//50 20 25 12 null null 37 30 null null null 75 62 null 70 null null 87 null null

public class Iterative_pre_in_post {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data, Node left, Node right) {
            this.data = data;
            this.left = left;
            this.right = right;
        }
    }

    public static class Pair {
        Node node;
        int state;

        Pair(Node node, int state) {
            this.node = node;
            this.state = state;
        }
    }

    public static void iterative(Node node){
        Stack<Pair> st = new Stack<>();
        Pair rtp = new Pair(node, 1);
        st.push(rtp);

        String pre = "";
        String in = "";
        String post = "";
        while(st.size()>0){ 
            Pair top = st.peek();
            if(top.state==1){//pre s++ left
                pre += top.node.data + " ";
                top.state++;

                if(top.node.left!=null){
                    Pair lp = new Pair(top.node.left, 1);
                    st.push(lp);
                }

            }
            else if(top.state==2){//in s++ right
                in += top.node.data + " ";
                top.state++;

                if(top.node.right!=null){
                    Pair rp = new Pair(top.node.right, 1);
                    st.push(rp);
                }
            }
            else{//post pop
                post += top.node.data+" ";
                st.pop();
            }
        }

        System.out.println(pre);
        System.out.println(in);
        System.out.println(post);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Integer n = in.nextInt();
        Integer[] arr = new Integer[n];
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }

        Node root = new Node(arr[0], null, null);
        Pair rp = new Pair(root, 1);
        Stack<Pair> st = new Stack<>();
        st.push(rp);
        int idx = 0;  // Start with index 0

        while (st.size() > 0) {
            Pair top = st.peek();

            if (top.state == 1) {
                idx++;
                if (idx < arr.length && arr[idx] != null) {
                    Node ln = new Node(arr[idx], null, null);
                    top.node.left = ln;
                    Pair lp = new Pair(ln, 1);
                    st.push(lp);
                } else {
                    top.node.left = null;
                }
                top.state++;
            }
            else if (top.state == 2) {
                idx++;
                if (idx < arr.length && arr[idx] != null) {
                    Node rn = new Node(arr[idx], null, null);
                    top.node.right = rn;
                    Pair rpNew = new Pair(rn, 1);
                    st.push(rpNew);
                } else {
                    top.node.right = null;
                }
                top.state++;
            }
            else {
                st.pop();
            }
        }

        // The binary tree is now constructed, you can add traversal or other operations here
    }
}