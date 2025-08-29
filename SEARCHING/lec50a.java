package SEARCHING;

public class lec50a {
  static int finMin(int [] arr){
    int st=0,end=arr.length-1;
    int ans=-1;
    while(st<=end){
      int mid=(st+end)/2;
      if(arr[mid]>arr[end]){
        st=mid+1;
      }
      else if(arr[mid]<arr[end]){
        ans=mid;
        end=mid-1;
      }
      else{
        end--;
      }

    }
    return ans;
  }
  public static void main(String[] args) {
    int [] arr ={2,3,4,5,7,1,2};
    System.out.println(finMin(arr));
  }
}
