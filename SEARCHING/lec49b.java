package SEARCHING;

public class lec49b {
  static int FirstOccurrence(int [] arr,int st , int end,int target){
    int fo=-1;
    while(st<=end){
      int mid=st+(end-st)/2;
      if(arr[mid] == target){
      fo=mid;
      end=mid-1;  
      }
      else if(target<arr[mid]){
        end=mid-1;
      }
      else{
        st=mid+1;
      }
    }
    return fo;
  }
  static int LastOccurrence(int [] arr,int st , int end,int target){
    int fo=-1;
    while(st<=end){
      int mid=st+(end-st)/2;
      if(arr[mid] == target){
      fo=mid;
      st=mid+1;
      }
      else if(target<arr[mid]){
        end=mid-1;
      }
      else{
        st=mid+1;
      }
    }
    return fo;
  }
  public static void main(String[] args) {
    int arr[] = { 1, 3, 4, 5, 5, 5,5,5, 6, 7};
    int target = 5;
    System.out.println(FirstOccurrence(arr, arr[0], arr[arr.length- 1],target));
    System.out.println(LastOccurrence(arr, arr[0], arr[arr.length- 1],target));

  }
}
