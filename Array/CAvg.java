public class CAvg{
  public static double cAvgN(int arr[]){
    int sum=0;
    for(int i:arr){
       sum+=i;
    }
    double avg=sum/arr.length;
    return avg;
  }
   public static void main(String arg[]){
    int arr[]={2,3,4,5,21};
    System.out.print(cAvgN(arr));
   }  
}
