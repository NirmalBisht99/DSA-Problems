package SEARCHING;

public class lec51a {
  static  boolean searchMatrix(int [][] a , int target){    // n = no of rows  ,  m = no of cols
      int n =a.length , m=a[0].length;

      int st =0 , end = n*m-1;

      while(st<=end){
        int mid =st + (end-st)/2;
        int midElt = a[mid/m][mid%m];
        
        if(midElt == target) return true;

        if(target < midElt){ 
          end = mid-1;
        }  else{
          st = mid+1;
        }
        }
        return false;
      }

  public static void main(String[] args) {
    int [][] arr = {{1,2,3,4},{5,6,7,8},{9,10,11,12}};
    int target =5;
   System.out.println(searchMatrix(arr,target));
  }
}
 