package SORTING_algo;

public class lec48c {
  static void swap(int [] arr,int a ,int b){
    int temp = arr[a];
   arr[a]=arr[b];
    arr[b]=temp;
  }
  static void sort(int[] arr){
    int low=0,mid=0,high=arr.length-1;

    //explore the unknown region
    while (mid<=high) {
      if(arr[mid] == 0){
          swap(arr,low,mid);
          mid++;
          low++;
      }
      else if(arr[mid]==1){
        mid++;
      }
      else{
        swap(arr,mid,high);
        high--;
      }
      
    }
  }
     public static void main(String[] args) {
      int [] arr={2,1,1,2,2,0,0,1,1,2,2,0,1};
          sort(arr);
          for (int i : arr) {
              System.out.print(i+" ");
          }
     } 
}
 