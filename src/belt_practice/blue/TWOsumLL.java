package belt_practice.blue;

import java.util.Scanner;

class Node {
    int data;
    Node next;
    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class TWOsumLL {
    public static void findPair(Node head, int X) {
        Node first = head;
        while (first != null) {
            Node second = first.next;
            while (second != null) {
                if (first.data + second.data == X) {
                    System.out.println(Math.min(first.data, second.data) + " " + Math.max(first.data, second.data));
                    return; // Found the first occurrence, so we stop
                }
                second = second.next;
            }
            first = first.next;
        }
        System.out.println(-1); // No valid pair found
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int X = sc.nextInt();

        Node head = null, tail = null;
        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();
            Node newNode = new Node(val);
            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        findPair(head, X);
    }
}

