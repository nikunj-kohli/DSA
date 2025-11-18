package linkedList.singly;

import java.util.Scanner;

public class nthNodefromEnd {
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

    public static Node Nthfromlast(Node head, int idx){
        int size = 0;
        Node temp = head;
        while(temp!=null){
            temp = temp.next;
            size++;
        }
        int m = size - idx + 1;
        temp = head;
        for(int i = 1; i<m; i++){
            temp = temp.next;
        }
        return temp;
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
        Node result = Nthfromlast(head, idx);
        System.out.print(result.data);


    }
}
