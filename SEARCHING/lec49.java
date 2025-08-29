package SEARCHING;
public class lec49 {
  static boolean binarySearch(int [] arr , int target){
   int n =arr.length;
   int st = 0;
   int end=n-1;
   
   while(st<=end){
    int mid=st+(end-st)/2;
    if(target == arr[mid]){
      return true; 
    }
    else if(target>arr[mid]){
      st=mid+1;

    }
    else{
      end=mid-1;
    }
   }
   return false;
  }
  static boolean recBinarySearch(int [] arr ,int st , int end, int target){
      if(st>end) return false;  // base case
        int mid=st+(end-st)/2;
      if(arr[mid] == target){
          return true;
      }
        else if(target>arr[mid]){
          return recBinarySearch(arr, mid+1, end, target);
        }
        else{
          return recBinarySearch(arr, st, mid-1, target);
        }
              }
  
 
   public static void main(String[] args) {
    int [] arr={1,2,4,5,7,8};
    int n =arr.length;
    int target = 4;
    System.out.print(binarySearch(arr, target));
    System.out.println();
    System.out.print(recBinarySearch(arr,arr[0], arr[n-1], target));
  }
}
