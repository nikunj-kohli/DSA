package Trees.Generic;
import java.util.*;
public class Iterative_Preorder_Postorder {
    static class Node{
        int data;
        ArrayList<Node> children = new ArrayList<>();
    }

    static class Pair{
        Node node;
        int state;
        Pair(Node node, int state){
            this.node = node;
            this.state = state;
        }
    }

    public static void Iterate(Node node){
        Stack<Pair> st = new Stack<>();
        st.push(new Pair(node, -1));

        String pre = "";
        String post = "";

        while (st.size()>0){
            Pair top = st.peek();
            if(top.state == -1){
                pre += top.node.data + " ";
                top.state++;
            }
            else if(top.state == top.node.children.size()){
                post += top.node.data + " ";
                st.pop();
            }
            else{
                Pair cp = new Pair(top.node.children.get(top.state), -1);
                st.push(cp);

                top.state++;
            }
        }
        System.out.println(pre);
        System.out.println(post);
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
                Node t = new Node();
                t.data = arr[i];
                if(st.size()>0) st.peek().children.add(t);
                else root = t;
                st.push(t);
            }
        }
    }
}
