class Peak{
  public static void findPeak(int arr[]){
    int ans=-1;
    int left=0;
    int right=arr.length-1;
    while(left<=right){
      int mid=left+(right-left)/2;
      if(arr[mid]>=arr[mid+1]){
        ans=mid;
        right=mid-1;
      }else{
        left=mid+1;
      }
    }
    System.out.println("the ans is=>"+ans);
  }
  public static void main(String[] args) {
    int[] arr1 = { 1, 3, 5, 7, 6, 4, 2 };
    findPeak(arr1);
  }
}