package belt_practice.blue;

import java.util.Scanner;

public class ifCycleOrNot {
    static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node insertAtEnd(Node head, int data) {
        Node newNode = new Node(data);
        if (head == null) {
            return newNode;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
        return head;
    }

    public static boolean ifCycle(Node head) {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true;
            }
        }
        return false;
    }

    public static void createCycle(Node head, int x){
        if(x>0){
            Node temp = head;
            Node cyclenode = head;
            int count = 1;
            while(temp.next!=null){
                if(count==x){
                    cyclenode=temp;
                }
                temp=temp.next;
                count++;
            }
            if(x==0){
                temp.next=head;
            }
            else if(cyclenode!=null){
                temp.next=cyclenode;
            }
        }
    }


    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        Node head = null;

        for (int i = 0; i < n; i++) {
            int a = in.nextInt();
            head = insertAtEnd(head, a);
        }

        int x = in.nextInt();
        createCycle(head, x);
        boolean cycle = ifCycle(head);
        System.out.print(cycle ? "true" : "false");
    }
}
