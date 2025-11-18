package belt_practice.blue;

import java.util.Scanner;

public class reverseDoubly {
    static class Node{
        int data;
        Node next;
        Node prev;
        Node(int data){
            this.data=data;
            this.next=null;
            this.prev=null;
        }
    }

    public static Node InsertAtEnd(Node head, int data){
        Node newNode = new Node(data);
        if(head==null){
            return newNode;
        }
        Node temp = head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newNode;
        newNode.prev=temp;
        return head;
    }

    public static Node reverse(Node head){
        Node current = head;
        Node newHead = null;
        while(current!=null){
            Node temp = current.prev;
            current.prev=current.next;
            current.next=temp;

            newHead=current;
            current=current.prev;
        }
        return newHead;
    }

    public static void display(Node head){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Node head = null;
        int n = in.nextInt();
        for(int i = 0; i<n; i++){
            int a = in.nextInt();
            head=InsertAtEnd(head, a);
        }
        head=reverse(head);
        display(head);
    }
}
