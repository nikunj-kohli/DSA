package Trees.Generic;
import java.util.*;
public class Node_To_Root {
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

    public static void display(Node node){
        String str = node.data + " -> ";
        for( Node child : node.children){
            str+= child.data + ", ";
        }
        System.out.println(str);

        for(Node child : node.children){
            display(child);
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }
        int target = in.nextInt();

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
        System.out.print(path(root, target));
    }
}
