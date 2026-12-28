
public class Doubly_Link_List {
    static class Node {
        int data;
        Node next;
        Node previous;
        public Node(int data) {
            this.data = data;
            this.previous = null;
            this.next = null;
        }
    }
    Node head;
    Node tail;
    int size = 0;
    Doubly_Link_List() {
        head = null;
        tail = null;
        size = 0;
    }
    // Insert a node at the beginning
    public void insertAtHead(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head.previous = newNode;
            head = newNode;
        }
        size++;
    }
    // Insert a node at the end
    public void insertAtTail(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.previous = tail;
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }
    // Insert a node at the given position
    public void insertAtPosition(int position, int data) {
        if (position < 1 || position > size + 1) {
            System.out.println("Invalid position");
            return;
        }
        if (position == 1) {
            insertAtHead(data);
            return;
        }
        if (position == size + 1) {
            insertAtTail(data);
            return;
        }
        Node temp = head;

        // Find the node just before the given position
        for (int i = 1; i < position - 1; i++) {
            temp = temp.next;
        }

        Node newNode = new Node(data);
        Node nextNode = temp.next;

        newNode.previous = temp;
        newNode.next = nextNode;

        temp.next = newNode;
        nextNode.previous = newNode;

        size++;
    }

    // Delete the first node
    public void deleteHead() {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (head == tail) {
            head = null;
            tail = null;
            size = 0;
            return;
        }

        Node curr = head;

        head = head.next;
        head.previous = null;
        curr.next = null;

        size--;
    }

    // Delete the last node
    public void deleteTail() {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (head == tail) {
            head = null;
            tail = null;
            size = 0;
            return;
        }

        Node curr = tail;

        tail = tail.previous;
        tail.next = null;
        curr.previous = null;

        size--;
    }

    // Delete a node at the given position
    public void deleteAtPosition(int position) {

        if (position < 1 || position > size) {
            System.out.println("Invalid position");
            return;
        }

        if (position == 1) {
            deleteHead();
            return;
        }

        if (position == size) {
            deleteTail();
            return;
        }

        Node curr = head;

        for (int i = 1; i < position; i++) {
            curr = curr.next;
        }

        Node prevNode = curr.previous;
        Node nextNode = curr.next;

        prevNode.next = nextNode;
        nextNode.previous = prevNode;

        curr.previous = null;
        curr.next = null;

        size--;
    }

    // Print the list from beginning to end
    public void displayForward() {

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    // Print the list from end to beginning
    public void displayBackward() {

        Node temp = tail;

        while (temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.previous;
        }

        System.out.println("NULL");
    }

    public int getSize() {
        return size;
    }

    public static void main(String[] args) {

        Doubly_Link_List list = new Doubly_Link_List();

        list.insertAtHead(10);
        list.insertAtTail(20);
        list.insertAtTail(30);
        list.insertAtTail(40);

        list.displayForward();

        list.insertAtPosition(3, 25);
        list.displayForward();

        list.displayBackward();

        list.deleteHead();
        list.deleteTail();

        list.displayForward();

        list.deleteAtPosition(2);
        list.displayForward();

        System.out.println("Size: " + list.getSize());
    }
}
