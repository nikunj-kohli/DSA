package linkedList;

public class basicsll {
    public static class Node{
        int data; //wrote this because i want to store integers in a single node
        Node next; //wrote this because it will store the address of next Node
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }

    public static void display(Node head){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
    }

    public static void displayr(Node head){
        if(head==null)return;
        System.out.print(head.data+" ");
        displayr(head.next);
    }

    //reversing the ll using recursion
    public static void reverse(Node head){
        if(head==null) return;
        reverse(head.next);
        System.out.print(head.data+" ");
    }

    public static void InsertAtEnd(Node head, int val){
        Node temp = new Node(val);
        Node t = head;
        while(temp.next!=null){
            t = t.next;
        }
         t.next=temp;
    }



    public static int length(Node head){
        int count = 0;
            Node temp = head;
        while(temp !=null){
            count++;
            temp=temp.next;
        }
        return count;
    }

    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        a.next=b;
        b.next=c;
        c.next=d;
//        display(a);
        displayr(a);
        System.out.println();
        reverse(a);
        System.out.println();
        System.out.println(length(a));
    }

}
