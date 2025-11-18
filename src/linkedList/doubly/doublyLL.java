package linkedList.doubly;

public class doublyLL {
    public static class Node{
        int val;
        Node next;
        Node prev;
        Node(int val){
            this.val=val;
        }
    }

    public static void display(Node head){
        Node temp = head;
        while (temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
        System.out.println();
    }

    public static void displayR(Node head){
        Node temp = head;
        while (temp.next!=null){
            temp=temp.next;
        }

        while (temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.prev;
        }
        System.out.println();


    }


    public static void display2(Node random){
        Node temp = random;
        while(temp.prev!=null){
            temp=temp.prev;
        }

        //print
        while (temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
        System.out.println();


    }

    public static Node insertAtHead(Node head, int x){
        Node t = new Node(x);
        t.next=head;
        head.prev=t;
        head=t;
        return head;

    }
    //when tail is given
    public static Node insertAtTail(Node tail, int x){
        Node t = new Node(x);
        tail.next=t;
        t.prev=tail;
        tail=t;
        return tail;
    }

    public static Node insertAtAnyIndex(Node head, int value, int x){
        Node t = new Node(value);
        Node temp = head;
        for(int i = 1; i<=x-1; i++){
            if(temp==null || temp.next==null) return head;
            temp=temp.next;
        }

        if(temp.next==null){
            return insertAtTail(temp, value);
        }
        temp.next.prev=t;
        t.prev=temp;
        t.next=temp.next;
        temp.next=t;
        return head;
    }
    

    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);
        Node f = new Node(6);
        a.next=b;
        b.prev=a;
        b.next=c;
        c.prev=b;
        c.next=d;
        d.prev=c;
        d.next=e;
        e.prev=d;
        e.next=f;
        f.prev=e;

//        display(a);
//        displayR(a);
//        display2(e);
//        Node newHead = insertAtHead(a, 35);
//        Node newTail = insertAtTail(f, 12);
//        display(newHead);
//        display(a);
        insertAtAnyIndex(a, 123, 3);
        display(a);

    }
}
