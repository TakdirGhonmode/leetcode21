public class OneSide{
  public static void oneSide(int arr[]){
    int left=0;
    int right=arr.length-1;
    while(left<=right){
      if(arr[left]==1 && arr[right]==0){
        int temp=arr[left];
        arr[left]=arr[right];
        arr[right]=temp;
      }else if(arr[left]==0){
        left++;
      }else{
        right--;
      }
    }
    for(int i:arr){
      System.out.print(" "+i);
    }
  }
  public static void main(String arg[]){
    int arr[]={0,0,1,0,1,0,0,0,1,1,1,0,1,1,1,0};
    oneSide(arr);
  }
}
