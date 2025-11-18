package Trees.BinarySearch;

import java.util.Scanner;

public class Replacing_Sum_Larger {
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

    public static int sum = 0;

    public static void rwsol(Node node){
        if(node==null) return;
        rwsol(node.right);


        int od = node.data;
        node.data = sum;
        sum += od;


        rwsol(node.left);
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
        int [] arr = new int [n];
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }

        Node root = construct(arr, 0, n-1);
        rwsol(root);
    }
}
