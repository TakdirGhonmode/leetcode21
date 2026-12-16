public class Reverse{
  public static void main(String arg[]){
    int arr[]={21,32,45,76,87,97,86};
    System.out.print("[");
    for(int i=0;i<arr.length;i++){
      System.out.print(arr[i]+",");
    }
    System.out.print("]");
    System.out.println("");
    System.out.print("[");
    for(int i=arr.length-1;i>=0;i--){
      System.out.print(arr[i]+",");
    }
    System.out.print("]");
  }
}