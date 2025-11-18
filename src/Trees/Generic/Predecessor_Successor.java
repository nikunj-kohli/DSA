package Trees.Generic;
import java.util.*;
public class Predecessor_Successor {
    static class Node{
        int data;
        ArrayList<Node> children = new ArrayList<>();
    }

    static Node successor;
    static Node predecessor;
    static int state;

    public static void presuck(Node node, int data){
        if(state==0){
            if(node.data == data){
                state = 1;
            }
            else{
                predecessor = node;
            }
        }

        else if(state==1){
            successor=node;
            state=2;
        }

        for (Node child : node.children){
            presuck(child, data);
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

        presuck(root, data);

        System.out.print(predecessor.data + " " + data + " " + successor.data);

    }
}
