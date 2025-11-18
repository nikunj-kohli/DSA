package linkedList;

import java.util.Scanner;

public class middle_node {

    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }

    public static Node insert(Node head, int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
        }

        else{
            Node temp = head;
            while(temp.next!=null){
                temp=temp.next;
            }
            temp.next=newNode;
        }
        return head;
    }


    public static Node findMiddle(Node head){
        if(head==null){
            return null;
        }

        Node slow = head;
        Node fast = head;

        while (fast!=null && fast.next != null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }

    public static void display(Node head){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Node head = null;
        int n = in.nextInt();
        for(int i = 0; i<n; i++){
            int a= in.nextInt();
            head = insert(head, a);
        }

        Node middle = findMiddle(head);
        System.out.print(middle.data);
    }

}
