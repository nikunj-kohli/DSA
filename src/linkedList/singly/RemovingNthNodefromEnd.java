package linkedList.singly;

import java.util.Scanner;

public class RemovingNthNodefromEnd {
    static class Node{
        Node next;
        int data;
        Node(int data){
            this.next=null;
            this.data=data;
        }
    }

    public static Node InsertAtEnd(Node head, int data){
        Node newNode = new Node(data);
        if(head==null){
            return newNode;
        }
        Node temp = head;
        while(temp.next!=null){
            temp = temp.next;
        }
        temp.next=newNode;
        return head;
    }

    public static Node Removing(Node head, int idx){
        Node slow = head;
        Node fast = head;
        for(int i = 1; i<=idx; i++){
            fast=fast.next;
        }
        while (fast.next!=null){
            slow=slow.next;
            fast=fast.next;
        }
        slow.next=slow.next.next;
        return head;
    }



    static void display(Node head){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }

    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Node head = null;
        int n = in.nextInt();
        for(int i = 0; i<n; i++){
            int a = in.nextInt();
            head = InsertAtEnd(head, a);
        }
//        display(head);

        int idx = in.nextInt();

        Removing(head, idx);
        display(head);



    }
}
