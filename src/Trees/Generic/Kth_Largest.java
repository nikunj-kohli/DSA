package Trees.Generic;
import java.util.*;
public class Kth_Largest {

    static int floor = Integer.MIN_VALUE;
    static class Node{
        int data;
        ArrayList<Node> children = new ArrayList<>();
    }

    public static void func(Node node, int data){

        if(node.data < data){
            floor = Math.max(floor, node.data);
        }

        for (Node child : node.children){
            func(child, data);
        }
    }

    public static int kth(Node node, int k){
        int f = Integer.MIN_VALUE;
        int factor = Integer.MAX_VALUE;
        for (int i = 0; i < k; i++) {
         func(node, f);
         factor = floor;
         f = Integer.MIN_VALUE;
        }
        return factor;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }
        int k = in.nextInt();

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

        System.out.print(kth(root, k));


    }
}
