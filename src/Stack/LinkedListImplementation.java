package Stack;

public class LinkedListImplementation {

    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.next=null;
            this.data=data;
        }
    }

    public static class LLStack{
        Node head = null;
        int size = 0;
        void push (int x){
            Node temp = new Node(x);
            temp.next=head;
            head=temp;
            size++;
        }

        void display(){
            Node temp = head;
            while(temp!=null){
                System.out.print(temp.data+" ");
                temp=temp.next;
            }
        }

        int pop(){
            if(head==null){
                System.out.print("empty");
                return -1;
            }
            head=head.next;
            size--;
            return head.data    ;
        }

        int peek(){
            if(head==null){
                System.out.print("empty");
            }
            return head.data;
        }
    }

    public static void main(String[] args) {
        LLStack st = new LLStack();
        st.push(1);
        st.push(4);
        st.push(6);
        st.push(3);
        st.push(6);
        st.display();
        st.pop();
        System.out.println();
        st.display();
        System.out.println();
        System.out.print(st.peek());
    }
}
