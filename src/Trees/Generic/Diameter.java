package Trees.Generic;
import java.util.*;
public class Diameter {
    static class Node {
        int data;
        ArrayList<Node> children = new ArrayList<>();
    }

    static int dia = 0;
    public static int height(Node node){
        int ht = -1;
        int sht = -1;

        for(Node child : node.children){
            int ch = height(child);
            if(ch>ht){
                sht = ht;
                ht = ch;
            }

            else if(ch>sht){
                sht = ch;
            }
        }
        if(sht + ht + 2 > dia){
            dia = sht + ht + 2;
        }

        ht += 1;

        return ht;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }

        Node root = null;
        Stack<Node> st = new Stack<>();
        for (int i = 0; i < n; i++) {
            if (arr[i] == -1) st.pop();
            else {
                Node t = new Node();
                t.data = arr[i];
                if (st.size() > 0) st.peek().children.add(t);
                else root = t;
                st.push(t);
            }
        }
        height(root);
        System.out.print(dia);
    }
}