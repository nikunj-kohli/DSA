package Trees.BinarySearch;

import java.util.Scanner;

public class Size_Sum_Max_Min {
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

    public static int size(Node node){
        if(node==null) return 0;

        int ls = size(node.left);
        int rs = size(node.right);
        int ts = ls + rs + 1;
        return ts;
    }

    public static int sum(Node node){
        if(node==null) return 0;
        int ls = sum(node.left);
        int rs = sum(node.right);
        int ts = ls + rs + node.data;
        return ts;
    }

    public static int max(Node node){
        if(node.right != null){
            max(node.right);
        }
        return node.data;
    }

    public static int min(Node node){
        if(node.left!=null){
            min(node.left);
        }
        return node.data;
    }

    public static boolean find(Node node, int data){
        if(data>node.data){
            return find(node.right, data);
        }
        else if(data<node.data){
            return find(node.left, data);
        }
        else{
            return true;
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
        System.out.println(size(root));
        System.out.println(sum(root));
        System.out.println(min(root));
        System.out.println(max(root));
    }
}
