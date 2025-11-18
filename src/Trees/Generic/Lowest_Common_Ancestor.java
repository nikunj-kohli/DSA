package Trees.Generic;
import java.util.*;

public class Lowest_Common_Ancestor {
    static class Node{
        int data;
        ArrayList<Node> children = new ArrayList<>();
    }

    public static ArrayList path(Node node, int data){
        if(node.data==data){
            ArrayList<Integer> list = new ArrayList<>();
            list.add(node.data);
            return list;
        }

        for(Node child : node.children){
            ArrayList<Integer> ptc = path(child, data);
            if(ptc.size()>0){
                ptc.add(node.data);
                return ptc;
            }
        }
        return new ArrayList<>();
    }

    public static Node getTail(Node node){
        while(node.children.size()==1){
            node = node.children.get(0);
        }
        return node;
    }

    public static int lca(Node node, int d1, int d2){
        ArrayList<Integer> p1 = path(node, d1);
        ArrayList<Integer> p2 = path(node, d2);

        int i = p1.size()-1;
        int j = p2.size()-1;

        while (i>=0 && j>=0 && p1.get(i)==p2.get(j)){
            i--;
            j--;
        }

        i++;
        j++;

        return p1.get(i);

    }

//    public static void display(Node node){
//        String str = node.data + " -> ";
//        for( Node child : node.children){
//            str+= child.data + ", ";
//        }
//        System.out.println(str);
//
//        for(Node child : node.children){
//            display(child);
//        }
//    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }
        int d1 = in.nextInt();
        int d2 = in.nextInt();

        Node root = null;
        Stack<Node> st = new Stack<>();
        for (int i = 0; i < n; i++) {
            if(arr[i]==-1) st.pop();
            else{
                Node t= new Node();
                t.data = arr[i];
                if(st.size()>0) st.peek().children.add(t);
                else root = t;
                st.push(t);
            }
        }
        System.out.print(lca(root, d1, d2));
    }
}
