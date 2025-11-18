package linkedList;

//class Node {
//    int data;
//    Node next;
//    Node(int data){
//        this.data=data;
//        this.next=null;
//    }
//}

import java.util.Scanner;

public class searching{

    public static Node insert(Node head, int data){
        Node newNode = new Node(data);
        if(head==null){
            head=newNode;
        }
        else{
            Node temp = head;
            while(temp.next!=null){
                temp=temp.next;
            }
            temp.next = newNode;
        }
        return head;
    }

    public static boolean search(Node head, int x){
        Node temp = head;
        while(temp!=null){
            if(temp.data==x){
                return true;
            }
            temp=temp.next;
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Node head = null;
        int n = in.nextInt();
        for(int i = 0; i<n; i++){
            int a = in.nextInt();
            head=insert(head,a);
        }
        int target=in.nextInt();
        boolean result = search(head, target);
        System.out.print(result ? "true" : "false");
    }

}
