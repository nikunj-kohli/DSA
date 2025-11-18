package belt_practice.blue;

import java.util.Scanner;

public class dutch_national_flag_ll {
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
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newNode;
        return head;
    }

    public static Node dnf(Node head){
        int count0 = 0, count1 = 0, count2 = 0;
        Node temp = head;
        while(temp!=null){
            if(temp.data==0) count0++;
            else if(temp.data==1) count1++;
            else if(temp.data==2) count2++;
            temp=temp.next;
        }
        temp=head;

        while(count0-- > 0){
            temp.data=0;
            temp=temp.next;
        }

        while(count1-- > 0){
            temp.data=1;
            temp=temp.next;
        }

        while(count2-- > 0){
            temp.data=2;
            temp=temp.next;
        }
        return head;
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
        head=dnf(head);
        display(head);

    }

}
