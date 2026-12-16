public class SinglyLinkedList {

    // =========================
    // Node Class
    // =========================
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Variables
    private Node head;
    private Node tail;
    private int size;

    // Constructor
    public SinglyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    // =========================
    // INSERTION
    // =========================

    // Insert at beginning
    public void insertAtHead(int data) {
        // TODO
        Node newNode=new Node(data);
        if(head==null && tail==null){
          head=newNode;
          tail=newNode;
        }else{
          newNode.next=head;
          head=newNode;
        }
        size++;
    }

    // Insert at end
    public void insertAtTail(int data) {
        // TODO
        Node newNode=new Node(data);
        if(head==null && tail==null){
          head=newNode;
          tail=newNode;
        }else{
          tail.next=newNode;
          tail=newNode;
        }
    }

    // Insert at specific position (1-based)
    public void insertAtPosition(int position, int data) {
        // TODO
        if(position<1 || position>size+1){
          System.out.print("not the posible..........");
          return;
        }
        if(position == 1){
          insertAtHead(data);
          return;
        }
        if(position==size+1){
          insertAtTail(data);
        }
        Node prev=head;
        for(int i=1;i<=position-2;i++){
          prev=prev.next;
        }
        Node newNode=new Node(data);
        newNode.next=prev.next;
        prev.next=newNode;
        size++;
    }

    // Insert before value
    public void insertBeforeValue(int target, int data) {
        // TODO
    }

    // Insert after value
    public void insertAfterValue(int target, int data) {
        // TODO
    }

    // =========================
    // DELETION
    // =========================

    // Delete from beginning
    public void deleteAtHead() {
        // TODO
        if(head==null){
          System.out.println("Abe kahi data ch tr nahi aahe be itheee");
          return;
        }
        head=head.next;
        size--;
        if(head==null){
          tail=null;
        }
    }

    // Delete from end
    public void deleteAtTail() {
        // TODO
        if(head==null){
          System.out.println("the link list is already empty");
          return;
        }
        if(head==tail){
          head=null;
          tail=null;
          size=0;
          return;
        }
        Node temp=head;
        for(int i=1;i<size-2;i++){
          temp=temp.next;
        }
        temp.next=null;
        tail=temp;
        size--;
    }

    // Delete at specific position
    public void deleteAtPosition(int position) {
        // TODO
        if(position<1 || position>size+1){
          System.out.print("not the posible..........");
          return;
        }
        if(position==1){
          deleteAtHead();
          return;
        }
        if(position==size){
          deleteAtTail();
          return;
        }
        Node prev=head;
        for(int i=1;i<=position-2;i++){
          prev=prev.next;
        }
        Node curr=prev.next;
        Node forword=curr.next;
        prev.next=forword;
        curr.next=null;
        size--;
    }

    // Delete by value
    public void deleteByValue(int data) {
        // TODO
    }

    // Delete all occurrences
    public void deleteAllOccurrences(int data) {
        // TODO
    }

    // =========================
    // UPDATE
    // =========================

    // Update at beginning
    public void updateAtHead(int data) {
        // TODO
    }

    // Update at end
    public void updateAtTail(int data) {
        // TODO
    }

    // Update at position
    public void updateAtPosition(int position, int data) {
        // TODO
        if(position<1 || position>size+1){
          System.out.print("not the possible");
          return;
        }
        Node temp=head;
        for(int i=1;i<=position-1;i++){
          temp=temp.next;
        }
        temp.data=data;
    }

    // Update by value
    public void updateByValue(int oldData, int newData) {
        // TODO
        Node temp=head;
        while(temp!=null){
          if(temp.data==oldData){
            temp.data=newData;
            return ;
          }
          temp=temp.next;
        }
        System.out.println("Sorry bro it is not avilable in the list....");
    }

    // =========================
    // SEARCHING
    // =========================

    public boolean search(int data) {
        // TODO
        Node temp=head;
        while(temp!=null){
          if(temp.data==data){
            return true;
          }
          temp=temp.next;
        }
        return false;
    }
    public int findPosition(int target){
      Node temp=head;
      int position=1;
      while(temp!=null){
        if(temp.data==target){
          return position;
        }
        temp=temp.next;
        position=position+1;
      }
      return -1;
    }

    // =========================
    // TRAVERSAL
    // =========================

    public void display() {
        // TODO
        Node temp=head;
        while(temp!=null){
          System.out.print(temp.data+"->");
          temp=temp.next;
        }
    }

    public int getSize() {
        // TODO
        return size;
    }

    // =========================
    // OTHER OPERATIONS
    // =========================

    public int findMiddle() {
        // TODO
        return -1;
    }

    public void reverse() {
        // TODO
    }

    public int findMax() {
        // TODO
        return -1;
    }

    public int findMin() {
        // TODO
        return -1;
    }

    // =========================
    // MAIN METHOD
    // =========================

    public static void main(String[] args) {

        SinglyLinkedList list = new SinglyLinkedList();

        // Test your methods here

    }
}
