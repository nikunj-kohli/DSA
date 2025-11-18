package Trees.BinarySearch;

import java.util.Scanner;

public class Print_Range {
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

    public static void pir(Node node, int d1, int d2){
        if(node==null) return;

        if(d1 < node.data && d2<node.data){
            pir(node.left,d1,d2);
        }
        else if(d1>node.data && d2>node.data){
            pir(node.right,d1,d2);
        }
        else{
            pir(node.left,d1,d2);
            System.out.println(node.data);
            pir(node.right,d1,d2);
        }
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

        Node root = construct(arr, 0, n -1);
    }
}
