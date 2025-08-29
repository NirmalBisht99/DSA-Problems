package ARRAY;

public class o_non_decreasing {
    static void reverse(int [] arr){
        int i=0;
        int j=arr.length-1;
        while(i<j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
    }


    static int[] sortsquares(int arr []){
        int i=0;
        int j=arr.length-1;
        int [] ans = new int[j+1];
        int k=0;
        while(i<=j){
            if(Math.abs(arr[i]) > Math.abs(arr[j])){
                ans[k++]=arr[i]*arr[i];
                i++;    
            }
            else{
                ans[k++]=arr[j]*arr[j];
                j--;
   }
 }
        return ans;
    }
    public static void main(String[] args) {
        int arr [] ={-10,-2,-2,4,5,11};
       int brr[]= sortsquares(arr);
       reverse(brr);
        for(int i=0;i<brr.length;i++){
            System.out.print(brr[i]+" ");
        }
    }
}

// or you can also remove that reverse process but you have to put the values of ans array from n-1 and then decrease so made a change of 
//k=n-1 and k-- wherever k++ exist in above code 