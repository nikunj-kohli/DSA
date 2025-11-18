package linkedList;

import java.util.Scanner;

public class Dutch_national_flag {
    static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node insert(Node head, int data) {
        if (head == null) {
            return new Node(data);
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = new Node(data);
        return head;
    }

    public static void printList(Node head) {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
    }

    public static Node sortLinkedList(Node head) {
        int count0 = 0, count1 = 0, count2 = 0;
        Node current = head;

        while (current != null) {
            if (current.data == 0) count0++;
            else if (current.data == 1) count1++;
            else count2++;
            current = current.next;
        }

        current = head;
        while (current != null) {
            if (count0 > 0) {
                current.data = 0;
                count0--;
            } else if (count1 > 0) {
                current.data = 1;
                count1--;
            } else {
                current.data = 2;
                count2--;
            }
            current = current.next;
        }

        return head;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        Node head = null;
        for (int i = 0; i < n; i++) {
            int value = scanner.nextInt();
            head = insert(head, value);
        }
        head = sortLinkedList(head);
        printList(head);
    }
}

