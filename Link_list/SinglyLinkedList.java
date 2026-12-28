
public class SinglyLinkedList {
    // Node stores data and the address of the next node
    private class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    private Node head;
    private Node tail;
    private int size;
    // Initialize an empty linked list
    public SinglyLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }
    // Insert a new node at the beginning
    public void insertAtHead(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
        size++;
    }
    // Insert a new node at the end
    public void insertAtTail(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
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
        Node prev = head;
        // Find the node just before the given position
        for (int i = 1; i < position - 1; i++) {
            prev = prev.next;
        }
        Node newNode = new Node(data);
        newNode.next = prev.next;
        prev.next = newNode;
        size++;
    }
    // Insert a node before the given value
    public void insertBeforeValue(int target, int data) {
        if (head == null) {
            return;
        }
        if (head.data == target) {
            insertAtHead(data);
            return;
        }
        Node prev = head;
        while (prev.next != null && prev.next.data != target) {
            prev = prev.next;
        }
        if (prev.next == null) {
            System.out.println("Value not found");
            return;
        }
        Node newNode = new Node(data);
        newNode.next = prev.next;
        prev.next = newNode;
        size++;
    }
    // Insert a node after the given value
    public void insertAfterValue(int target, int data) {
        Node temp = head;
        while (temp != null && temp.data != target) {
            temp = temp.next;
        }
        if (temp == null) {
            System.out.println("Value not found");
            return;
        }
        Node newNode = new Node(data);
        newNode.next = temp.next;
        temp.next = newNode;

        if (temp == tail) {
            tail = newNode;
        }

        size++;
    }

    // Delete the first node
    public void deleteAtHead() {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        head = head.next;
        size--;

        if (head == null) {
            tail = null;
        }
    }

    // Delete the last node
    public void deleteAtTail() {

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

        Node temp = head;

        // Stop at the node just before the tail
        while (temp.next != tail) {
            temp = temp.next;
        }

        temp.next = null;
        tail = temp;

        size--;
    }
    // Delete a node from the given position
    public void deleteAtPosition(int position) {
        if (position < 1 || position > size) {
            System.out.println("Invalid position");
            return;
        }
        if (position == 1) {
            deleteAtHead();
            return;
        }
        if (position == size) {
            deleteAtTail();
            return;
        }
        Node prev = head;

        for (int i = 1; i < position - 1; i++) {
            prev = prev.next;
        }

        Node curr = prev.next;

        prev.next = curr.next;
        curr.next = null;

        size--;
    }

    // Delete the first node containing the given value
    public void deleteByValue(int data) {

        if (head == null) {
            return;
        }

        if (head.data == data) {
            deleteAtHead();
            return;
        }

        Node prev = head;

        while (prev.next != null && prev.next.data != data) {
            prev = prev.next;
        }

        if (prev.next == null) {
            System.out.println("Value not found");
            return;
        }

        Node curr = prev.next;

        prev.next = curr.next;

        if (curr == tail) {
            tail = prev;
        }

        curr.next = null;
        size--;
    }

    // Delete every node containing the given value
    public void deleteAllOccurrences(int data) {

        Node dummy = new Node(0);
        dummy.next = head;

        Node prev = dummy;
        Node curr = head;

        while (curr != null) {

            if (curr.data == data) {

                prev.next = curr.next;

                if (curr == tail) {
                    tail = (prev == dummy) ? null : prev;
                }

                curr.next = null;
                size--;

                curr = prev.next;

            } else {
                prev = curr;
                curr = curr.next;
            }
        }

        head = dummy.next;

        if (head == null) {
            tail = null;
        }
    }

    // Change the data of the first node
    public void updateAtHead(int data) {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        head.data = data;
    }

    // Change the data of the last node
    public void updateAtTail(int data) {

        if (tail == null) {
            System.out.println("List is empty");
            return;
        }

        tail.data = data;
    }

    // Update the node at the given position
    public void updateAtPosition(int position, int data) {

        if (position < 1 || position > size) {
            System.out.println("Invalid position");
            return;
        }

        Node temp = head;

        for (int i = 1; i < position; i++) {
            temp = temp.next;
        }

        temp.data = data;
    }

    // Update the first node containing the old value
    public void updateByValue(int oldData, int newData) {

        Node temp = head;

        while (temp != null) {

            if (temp.data == oldData) {
                temp.data = newData;
                return;
            }

            temp = temp.next;
        }

        System.out.println("Value not found");
    }

    // Check whether the given value exists
    public boolean search(int data) {

        Node temp = head;

        while (temp != null) {

            if (temp.data == data) {
                return true;
            }

            temp = temp.next;
        }

        return false;
    }

    // Find the position of the given value
    public int findPosition(int target) {

        Node temp = head;
        int position = 1;

        while (temp != null) {

            if (temp.data == target) {
                return position;
            }

            temp = temp.next;
            position++;
        }

        return -1;
    }

    // Print all nodes
    public void display() {

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    // Return the total number of nodes
    public int getSize() {
        return size;
    }

    // Find the middle node using slow and fast pointers
    public int findMiddle() {

        if (head == null) {
            throw new IllegalStateException("List is empty");
        }

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow.data;
    }

    // Reverse the linked list
    public void reverse() {

        Node prev = null;
        Node curr = head;

        tail = head;

        while (curr != null) {

            Node nextNode = curr.next;

            curr.next = prev;

            prev = curr;
            curr = nextNode;
        }

        head = prev;
    }

    // Find the largest value in the list
    public int findMax() {

        if (head == null) {
            throw new IllegalStateException("List is empty");
        }

        int max = head.data;
        Node temp = head.next;

        while (temp != null) {
            max = Math.max(max, temp.data);
            temp = temp.next;
        }

        return max;
    }

    // Find the smallest value in the list
    public int findMin() {

        if (head == null) {
            throw new IllegalStateException("List is empty");
        }

        int min = head.data;
        Node temp = head.next;

        while (temp != null) {
            min = Math.min(min, temp.data);
            temp = temp.next;
        }

        return min;
    }

    public static void main(String[] args) {

        SinglyLinkedList list = new SinglyLinkedList();

        list.insertAtTail(10);
        list.insertAtTail(20);
        list.insertAtTail(30);
        list.insertAtTail(40);

        list.display();

        list.insertAtPosition(3, 25);
        list.display();

        list.deleteAtPosition(2);
        list.display();

        list.reverse();
        list.display();

        System.out.println("Size: " + list.getSize());
        System.out.println("Middle: " + list.findMiddle());
        System.out.println("Maximum: " + list.findMax());
        System.out.println("Minimum: " + list.findMin());
    }
}
