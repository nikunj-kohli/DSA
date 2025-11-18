package belt_practice.blue;

import java.util.Scanner;

public class middlenode {
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }

    public static Node InsertAtEnd(Node head, int data){
        Node newNode = new Node(data);
        if(head==null){
            return newNode;
        }
        Node temp = head;
        while (temp.next!=null){
            temp=temp.next;
        }
        temp.next=newNode;
        return head;
    }

    public static Node middle(Node head){
        Node slow = head;
        Node fast = head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }

    public static void main(String[] args) {
        Node head =null;
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        for(int i = 0; i<n; i++){
            int a = in.nextInt();
            head=InsertAtEnd(head, a);
        }
        if(head==null){
            System.out.print("empty");
            return;
        }
        Node middlenode = middle(head);
        System.out.print(middlenode.data);
    }
}
