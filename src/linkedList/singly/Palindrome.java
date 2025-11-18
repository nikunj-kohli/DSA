package linkedList.singly;
import java.util.*;

public class Palindrome {
    static class Node{
        Node next;
        int data;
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

    public static Node reverse(Node head){
        if(head.next==null || head==null) return head;
        Node newHead = reverse(head.next);
        head.next.next=head; //interchanging nodes
        head.next=null;
        return newHead;
    }

    public static boolean isPalindrome(Node head, Node head1){
        while(head!=null && head1!=null){
            if(head.data != head1.data){
                return false;
            }
            head=head.next;
            head1=head1.next;
        }
        return true;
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
            head = InsertAtEnd(head, a);
        }
        Node ReversedHEAD=reverse(head);
        display(ReversedHEAD);
        System.out.println();
        if(isPalindrome(head, ReversedHEAD)){
            System.out.print("true");
        }
        else{
            System.out.print("false");
        }
    }


}
