package Trees.BinarySearch;

import java.util.Scanner;

public class Add_Node {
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

    public static Node add(Node node, int data){
        if(node==null){
            return new Node(data, null, null);
        }
        if(data>node.data){
            node.right = add(node.right, data);
        } else if (data< node.data) {
            node.left = add(node.left, data);
        }
        else{

        }
        return node;
    }

    public static Node construct(int[] arr, int lo, int hi) {
        if (lo > hi) return null;
        int mid = (lo + hi) / 2;
        Node left = construct(arr, lo, mid - 1);
        Node right = construct(arr, mid + 1, hi);
        return new Node(arr[mid], left, right);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }


    }

}
