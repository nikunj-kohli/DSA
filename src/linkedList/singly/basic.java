package linkedList;

class LL {

    Node head;

    private int size;

    LL () {
        this.size=0;
    }

    class Node {
        String data;
        Node next;

        Node(String data) {
            this.data = data;
            this.next = null;
            size++;
        }
    }

    //add-first-end

    public void addFirst(String data){
        Node newNode  = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }

        newNode.next = head;
        head = newNode;
    }


    public void addLast(String data){
        Node newNode = new Node(data);
        if(head==null){
            head = newNode;
            return;
        }
        Node currNode = head;
        while (currNode.next != null){
            currNode = currNode.next;
        }

        currNode.next = newNode;
    }

    //deleteFirst
    public void deleteFirst() {
        if (head == null){
            System.out.print("The list is empty");
            return;
        }

        size--;
        head = head.next;
    }


    //deleteLast
    public void deleteLast() {
        if (head == null) {
            System.out.print("The list is empty");
            return;
        }

        size--;

        if (head.next == null){
            head = null;
            return;
        }

        Node secondLast = head;
        Node lastNode = head.next;
        while(lastNode.next != null ){
            lastNode = lastNode.next;
            secondLast = secondLast.next;
        }
        secondLast.next=null;
    }

    //print
    public void printList() {
        if (head==null){
            System.out.println("list");
            return;
        }
        Node currNode = head;
        while (currNode != null){
            System.out.print(currNode.data + " -> ");
            currNode = currNode.next;
        }

        System.out.println("NULL");
    }

    public int getSize(){
        return size;
    }


    public static void main(String[] args) {
        LL list = new LL();
        list.addFirst("this");
        list.addFirst("is");
        list.addFirst("a");
        list.addLast("list");
        list.printList();
        list.deleteFirst();
        list.printList();
        list.deleteLast();
        list.printList();
        System.out.print(list.getSize());
    }
}
