package Array;

public class Pns {
  public static void pns(int arr[]){
    int psum=0;
    int nsum=0;
    for(int i=0;i<arr.length;i++){
      if(arr[i]<0){
        nsum+=arr[i];
      }else{
        psum+=arr[i];
      }
    }
    System.out.println("the num is calculate of positive="+psum);
    System.out.println("the num is cal of negative="+nsum);
  }
  public static void main(String arg[]){
    int arr[]={12,-2,33,-12,-32,-54,56,75,-2};
    pns(arr);
  }  
}
