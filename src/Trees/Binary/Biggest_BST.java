package Trees.Binary;
import java.util.*;
public class Biggest_BST {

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

    public static class BSTPair{
        boolean isBST;
        int min;
        int max;
        Node lsbt;
        int lsbtsize;
    }

    public static BSTPair isBst(Node node){
        if(node == null){
            BSTPair bp = new BSTPair();
            bp.min = Integer.MAX_VALUE;
            bp.max = Integer.MIN_VALUE;
            bp.isBST = true;
            return bp;
        }

        BSTPair lp = isBst(node.left);
        BSTPair rp = isBst(node.right);

        BSTPair mp = new BSTPair();
        mp.isBST = lp.isBST && rp.isBST && node.data>=lp.max && node.data <= rp.min;
        mp.min = Math.min(node.data, Math.min(lp.min, rp.min));
        mp.max = Math.max(node.data, Math.max(lp.max, rp.max));

        if(mp.isBST){
            mp.lsbt = node;
            mp.lsbtsize = lp.lsbtsize + rp.lsbtsize + 1;
        }

        else if(lp.lsbtsize > rp.lsbtsize){
            mp.lsbt = lp.lsbt;
            mp.lsbtsize = lp.lsbtsize;
        }

        else{
            mp.lsbt = rp.lsbt;
            mp.lsbtsize = rp.lsbtsize;
        }
        return mp;
    }


    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        in.nextLine(); // consume the rest of the line

        String[] tokens = in.nextLine().split(" ");
        Integer[] arr = new Integer[n];
        for (int i = 0; i < n; i++) {
            if (tokens[i].equals("null")) {
                arr[i] = null;
            } else {
                arr[i] = Integer.parseInt(tokens[i]);
            }
        }


        Node root = build(arr);

    }

    public static Node build(Integer[] arr) {
        Node root = new Node(arr[0], null, null);
        Pair rp = new Pair(root, 1);
        Stack<Pair> st = new Stack<>();
        st.push(rp);
        int idx = 0;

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
            } else if (top.state == 2) {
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
            } else {
                st.pop();
            }
        }
        return root; // 🔧 FIXED: Added return statement
    }


}
