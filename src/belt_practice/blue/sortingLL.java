package belt_practice.blue;

import java.util.Scanner;

public class sortingLL {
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

    public static void display(Node head){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }

    public static Node sort(Node head){
        if(head==null||head.next==null){
            return head;
        }

        Node current = head;
        while(current!=null){
            Node min = current;
            Node temp = current.next;
            while(temp!=null){
                if(temp.data<min.data){
                    min=temp;
                }
                temp=temp.next;
            }
            int t = min.data;
            min.data = current.data;
            current.data=t;

            current=current.next;
        }
            return head;

    }


    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Node head = null;
        int n = in.nextInt();
        for(int i = 0; i<n; i++){
            int a = in.nextInt();
            head=InsertAtEnd(head, a);
        }
        head=sort(head);
        display(head);
    }
}
