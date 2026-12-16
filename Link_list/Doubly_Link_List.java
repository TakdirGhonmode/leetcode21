public class Doubly_Link_List {
   static class Node{
    int data;
    Node next;
    Node previous;

        public Node(int data) {
           this.data=data;
           this.previous=null;
           this.next=null;
        }
  } 
     Node head;
     Node tail;
     int size=0;
     Doubly_Link_List(){
      this.head=null;
      this.tail=null;
      this.size=0;
     }
     public void insertAtHead(int data){
      Node newNode=new Node(data);
      if(head==null && tail==null){
        head=newNode;
        tail=newNode;
      }else{
        newNode.next=head;
        head.previous=newNode;
        head=newNode;
      }
      size++;
     }
     public void insertAtTail(int data){
      Node newNode=new Node(data);
      if(head==null && tail==null){
        head=newNode;
        tail=newNode;
      }else{
        newNode.previous=tail;
        tail.next=newNode;
        tail=newNode;
      }
      size++;
     }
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
      size++;
  }
  public static void main(String arg[]){
    
  }
}
