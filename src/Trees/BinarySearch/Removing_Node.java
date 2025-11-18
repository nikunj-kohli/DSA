package Trees.BinarySearch;
//on 0 child remove it without any 2nd thought
//on left or right, remove and connect with other
//on both, get the max of the left child, and keep it in the place of deleted node and delete it from its original space too
public class Removing_Node {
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
    public static int max(Node node){
        if(node.right != null){
            max(node.right);
        }
        return node.data;
    }


    public static Node remove(Node node, int data){
        if(node==null) return null;
        if(data > node.data) node.right = remove(node.right, data);
        else if(data<node.data) node.left = remove(node.left, data);

        else{
            //work
            if(node.left != null && node.right != null){
                int lmax = max(node.left);
                node.data = lmax;
                node.left = remove(node.left, data);
                return node;
            }

            else if(node.left != null){
                return node.left;
            }

            else if(node.right != null){
                return node.right;
            }

            else{
                return null;
            }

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

}
