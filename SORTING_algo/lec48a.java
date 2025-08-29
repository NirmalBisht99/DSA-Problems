package SORTING_algo;

public class lec48a {
  static void sort(int [] arr){
    int n=arr.length;
    int x=-1,y=-1; 
    if(n<=1){
      return;
    }
    // process all adjacent elements
    for(int i=1;i<n;i++){
      if(arr[i-1]>arr[i]){
          if(x==-1){//1st conflict
            x=i-1;
            y=i;
          } 
          else{//2nd conflict
            y=i;
          }
      }
    }
    int temp = arr[x];
    arr[x]=arr[y];
    arr[y]=temp;

  }
    public static void main(String[] args) {
      int arr [] ={3,8,6,7,5,9,10};
      sort(arr);
      for(int val : arr){
        System.out.print(val + " ");
      }
    }
}
