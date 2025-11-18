package Trees.Generic;
import java.util.*;
public class Max_Subtree {
    static class Node{
        int data;
        ArrayList<Node> children = new ArrayList<>();
    }


    static int msn = 0;
    static int ms = 0;

    public static int returnsum(Node node){
        int sum = 0;

        for(Node child : node.children){
            int csum = returnsum(child);
            sum += csum;
        }

        sum += node.data;

        if(sum>ms){
            msn = node.data;
            ms = sum;
        }
        return sum;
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
        returnsum(root);
        System.out.print(msn + " " + ms);
}
}