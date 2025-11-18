package Trees.BinarySearch;

import java.util.Scanner;

public class Target_Sum_Pair {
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

    public static void travelprint(Node root, Node node, int t){
        travelprint(root, node.left, t);

        int comp = t - node.data;
        if(node.data<comp) {
            if (find(root, comp) == true) {
                System.out.println(node.data + " ");
            }
        }

        travelprint(root, node.right, t);
    }

    public static boolean find(Node node, int data){
        if(data>node.data){
            return find(node.right, data);
        }
        else if(data<node.data){
            return find(node.left, data);
        }
        else return true;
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

    }
}
