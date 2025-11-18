package Queue;

public class LLImplementationofQueue {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }

    public static class Queue{
        Node head =null;
        Node tail = null;
        int size = 0;
        public void add(int x){
            Node temp = new Node(x);
            if(size==0){
                head=tail=temp;
            }
            else{
                tail.next=temp;
                tail=temp;
            }
            size++;
        }

        public int peek(){
            if(size==0){
                System.out.print("Queue is Empty");
            }
            return head.data;
        }

        public int remove(){

            if(size==0){
                System.out.print("Queue is Empty");
                return -1;
            }
            int x =head.data;
            head=head.next;
            size--;
            return x;
        }


        public void display(){
            Node temp = head;
            while(temp!=null){
                System.out.print(temp.data+" ");
                temp=temp.next;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue();
        q.add(1);
        q.add(2);
        q.add(6);
        q.add(5);
        q.display();
        q.remove();
        q.display();
    }
}
