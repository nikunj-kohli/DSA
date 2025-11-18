package linkedList;

public class implementation {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }

    public static class linkedlist {
        Node head = null;
        Node tail = null;

        void InsertAtEnd(int val){
            Node temp = new Node(val);
            if(head==null){
                head=temp;
                tail=temp;
            }
            else{
                tail.next=temp;
            }
                tail=temp;
        }

        void DeleteAt(int idx){
            Node e = head;
            for(int i = 0; i<idx-1; i++){
                e = e.next;
            }
            e.next = e.next.next;
        }

        void InsertAtBegin(int val){
            Node temp = new Node(val);
            if(head==null){
                head=temp;
                tail=temp;
            }
            else{
                temp.next=head;
                head=temp;
            }
        }

        int size(){
            int count = 0;
            Node temp = head;
            while(temp!=null){
                count++;
                temp=temp.next;
            }
            return count;
        }

        void InsertAt(int idx, int val){
            Node t = new Node(val);
            Node temp = head;

            if(idx==size()){
                InsertAtEnd(val);
                return;
            }

            for(int i =0; i<idx-1; i++){
                temp=temp.next;
            }
            t.next=temp.next;
            temp.next=t;
        }

        void display(){
            Node temp = head;
            while(temp!=null){
                System.out.print(temp.data+" ");
                temp=temp.next;
            }
        }

        int getAt(int idx){
            Node temp = head;
            for(int i = 0; i<idx; i++){
                temp=temp.next;
            }
            return temp.data;
        }





    }
        public static void main(String[] args){
            linkedlist ll = new linkedlist();
            ll.InsertAtEnd(4);
            ll.InsertAtEnd(5);
            ll.InsertAtBegin(6);
            ll.InsertAtBegin(7);
            ll.InsertAt(4, 10);
            ll.display();
            System.out.println();
            System.out.print(ll.tail.data);
            System.out.println();
            System.out.print(ll.getAt(3));
            System.out.println();
            ll.DeleteAt(3);
            ll.display();
        }
}
