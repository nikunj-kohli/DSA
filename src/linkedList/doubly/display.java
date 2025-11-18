package linkedList.doubly;

public class display {

    Node head;

    // Insert a node at the beginning of the list
    public void insertFirst(int val) {
        Node node = new Node(val);
        node.next = head;
        node.prev = null;
        if (head != null) {
            head.prev = node;
        }
        head = node;
    }

    // Display the list from start to end
    public void display() {
        Node node = head; // Initialize node to head
        System.out.print("Doubly Linked List: ");
        while (node != null) {
            System.out.print(node.data + " -> ");
            node = node.next;
        }
        System.out.println("END");
    }

    // Insert a node at the end of the list
    public void insert(int val) {
        Node newNode = new Node(val);
        if (head == null) {
            head = newNode;
            return;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
        newNode.prev = current;
    }

    // Reverse the doubly linked list
    public void reverse() {
        Node temp = null;
        Node current = head;

        // Swap next and prev for all nodes
        while (current != null) {
            temp = current.prev;
            current.prev = current.next;
            current.next = temp;
            current = current.prev; // Move to the previous node
        }

        // Update head to the new front
        if (temp != null) {
            head = temp.prev;
        }
    }

    public static void main(String[] args) {
        display list = new display();
        list.insert(10);
        list.insert(20);
        list.insert(30);
        list.insert(40);

        System.out.println("Original List:");
        list.display();

        list.reverse();

        System.out.println("Reversed List:");
        list.display();
    }

    // Inner Node class
    private class Node {
        int data;
        Node next;
        Node prev;

        public Node(int data) {
            this.data = data; // Initialize data
            this.next = null;
            this.prev = null;
        }
    }
}
