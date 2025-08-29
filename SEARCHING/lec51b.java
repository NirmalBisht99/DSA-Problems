package SEARCHING;

public class lec51b {
  static boolean searchSorted(int [][] arr , int target){ int n=arr.length , m=arr[0].length;
    int i=0 , j=m-1;
    while (i<n && j>=0) {
        if(arr[i][j] == target){
          return true;
        }
          if(target < arr[i][j]){
            j--;
          }
          else{
            i++;
          }
    }
     return false; 
    
  }
  public static void main(String[] args) {
    int [][] arr={{1,4,7,11,15},{2,5,8,12,19},{3,6,9,16,22},{10,13,14,17,24}};
    int target=14;
    System.out.println(searchSorted(arr,target));
  }
}
