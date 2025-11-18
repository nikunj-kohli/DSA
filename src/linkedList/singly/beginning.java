package linkedList;

import java.util.Scanner;

//class Node{
//    int data;
//    Node next;
//    Node(int data) {
//        this.data=data;
//        this.next=null;
//    }
//}


public class beginning {

    public static Node insertBeginning(Node head, int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        return newNode;
    }

    public static Node deleteBegin(Node head) {
        if (head == null) {
            return null;
        }
        head=head.next;
        return head;
    }

    public static void printList(Node head){
        Node temp = head;
        while (temp != null){
            System.out.print(temp.data + " ");
            temp=temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Node head = null;
        int n=in.nextInt();

        for (int i = 0; i<n; i++){
            int a = in.nextInt();
            head=insertBeginning(head, a);
        }

        head = deleteBegin(head);
        printList(head);
    }



}
