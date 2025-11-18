package linkedList;

import java.util.Scanner;

public class remove_duplicates {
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
        if (head == null) {
            System.out.print(" ");
            return;
        }
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
    }

    public static Node removeDuplicates(Node head) {
        if (head == null) return null;

        Node current = head;
        while (current != null && current.next != null) {
            if (current.data == current.next.data) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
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
        head = removeDuplicates(head);
        printList(head);
    }
}

