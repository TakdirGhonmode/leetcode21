import java.util.Arrays;

public class TwoSum {
  public static int[][] twoSum(int arr[],int target){
    int ans=-1;
    int left=0;
    int right=arr.length-1;
    while(left<=right){
      if(arr[left]+arr[right]==target){
        return new int[][]{{arr[left],arr[right]}};
      }else if(arr[left]+arr[right]<target){
        left++;
      }else{
        right--;
      }
    }
    return new int[][]{{-1,-1}};
  }
  public static void main(String arg[]){
    int arr[]={12,13,14,15,25,28,29,34};
    int target=29;
    int ans[][]=twoSum(arr,target);
    System.out.println(Arrays.deepToString(ans));
  }
}
