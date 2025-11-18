package Trees.Binary;
import java.util.*;

public class LOT {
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

    public static void lot(Node node) {
        if (node == null) return;

        Queue<Node> mq = new ArrayDeque<>();
        mq.add(node);

        while (!mq.isEmpty()) {
            int levelSize = mq.size();
            for (int i = 0; i < levelSize; i++) {
                Node current = mq.remove();
                System.out.print(current.data + " ");

                if (current.left != null) {
                    mq.add(current.left);
                }
                if (current.right != null) {
                    mq.add(current.right);
                }
            }
            System.out.println(); // New line after each level
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        Integer[] arr = new Integer[n];
        for (int i = 0; i < n; i++) {
            if (in.hasNextInt()) {
                arr[i] = in.nextInt();
            } else {
                in.next(); // consume "null"
                arr[i] = null;
            }
        }
        in.close();

        if (n == 0 || arr[0] == null) {
            System.out.println("Empty tree");
            return;
        }

        Node root = new Node(arr[0], null, null);
        Pair rp = new Pair(root, 1);
        Stack<Pair> st = new Stack<>();
        st.push(rp);
        int idx = 0;

        while (!st.isEmpty()) {
            Pair top = st.peek();

            if (top.state == 1) {
                idx++;
                if (idx < arr.length && arr[idx] != null) {
                    Node ln = new Node(arr[idx], null, null);
                    top.node.left = ln;
                    Pair lp = new Pair(ln, 1);
                    st.push(lp);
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
                }
                top.state++;
            }
            else {
                st.pop();
            }
        }

        // Perform level order traversal
        lot(root);
    }
}