public class RDFS {
  public static int rdfs(int arr[]){
     int i=0; //0  
    int j=1;//1
    while(j<arr.length){
      if(arr[i]==arr[j]){
        j++;//0,0
      }else{
           i++;
            arr[i]=arr[j];
            j++;
      }
    }
    return i+1;
  }
  public static void main(String arg[]){
    int arr[]={0,0,0,0,1,1,2,2,3,3,3,3,3,3,3,3,4,4,4,4,4,4,4,5};
    int ans=rdfs(arr);
    System.out.print(ans);
  } 
}
