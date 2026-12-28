
public class Basic_W{
  private int arr[];
  private int capacity;
  private int top;
    public Basic_W(int capacity){
      this.capacity=capacity;
      this.arr=new int[capacity];
      this.top=-1;
    }
    public void middle(){
      if(top==-1 || top==1){
          System.out.println("the is have the :->"+top);
      }else{
      int size=top/2;
      while(top!=size){
         int removed=arr[top--];
      }
      System.out.println("the middle element is the =>"+arr[top]);
      }
    }
    public void push(int data){
       if(top==capacity-1){
        System.out.println("the stack is overflow");
       }else{
        arr[++top]=data;
        System.out.println("the insert data is the =>"+arr[top]);
       }
    }
    public boolean isEmpty() {
      return top==-1;
  }
  public boolean isFull() {
      return top==capacity-1;
  }
    public void pop(){
      if(top==-1){
        System.out.println("the stack is the underfloww");
      }else{
        int removed=arr[top--];
        System.out.println("the element is poped succesfully:->"+removed);
      }
    }
    public void peek(){
      if(top==-1){
        System.out.println("the stack is empty");
      }else{
        System.out.println("the element is peek succeesfully:->"+arr[top]);
      }
    }
    public void sized(){
      System.out.println("the stack sized is:->"+(top+1));
    }
   public void printdata(){
    if(top==-1){
      System.out.println("the stack is empty");
      return;
     }
    for(int i=0;i<=top;i++){
      System.out.println(arr[i]+" ");
    }
   }
  public static void main(String args[]){
  Basic_W stack = new Basic_W(3);
    stack.push(10);
    stack.push(20);
    stack.push(30);
    stack.push(40);
    stack.middle();
    // stack.peek();
    // stack.pop();
    // stack.peek();
    // stack.sized();
    stack.printdata();
  }
}