package SEARCHING;

public class lec50c {
  static int dupicate_search_ele(int [] arr , int target){
    int st = 0 , end = arr.length-1;
    while(st<= end){
      int mid=st +(end - st)/2;
      if(arr[mid] == target){
        return mid;
      }
      else if(arr[mid] == arr[st] && arr[mid] == arr[end]){
        st++;
        end--;
      }
      else if(arr[mid] <= arr[end]){
        if(target > arr[mid] && target <= arr[end]){
          st = mid+1;
        }
        else{
          end = mid-1;
        }
      } 
       else {
         if(target >= arr[st] && target < arr[mid]){
          end = mid -1;
         }
         else{
          st = mid + 1;
         }
       }


    }
    return -1;
  }
  public static void main(String[] args) {
    int [] arr = {1,2,2,2,3,3,3,4,4,1,1,1,1};
    int target=4;
    System.out.println(dupicate_search_ele(arr, target));
  }
}



