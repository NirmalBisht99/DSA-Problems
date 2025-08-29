package SORTING_algo;

public class lec47a { 
    static void display(int[] arr){
        for(int i:arr){
            System.out.print(i+" ");
        }
    }
    static int findMax(int [] arr){
        int n=arr.length;
        int max=Integer.MIN_VALUE; 
        for(int i=0;i<n;i++){
            if(arr[i]>max)
            max=arr[i];    
        }
        return max;
    }
    // static void countSort(int [] arr){
    //       // find the largest element of array
    //      int mx=findMax(arr);
    //      int [] freq_arr = new int[mx+1];  // +1 to include 0 index also
    //      for(int i=0;i<arr.length;i++){
    //         freq_arr[arr[i]]++;
    //      }
    //      int k=0;
    //      for(int i=0;i<freq_arr.length;i++){
    //         for(int j=0;j<freq_arr[i];j++){
    //              arr[k++]=i;
    //         }
    //      }
    //     } 
    static void countSort(int [] arr){
        int n=arr.length;
        int [] output = new int[n];  
         int mx=findMax(arr);  // find the largest element of array
         int [] freq_arr = new int[mx+1];  // +1 to include 0 index also
         for(int i=0;i<arr.length;i++){     // Make freq array
            freq_arr[arr[i]]++;
         }

         // Make pref sum array of freq_arr
        for(int i=1;i<freq_arr.length;i++){
            freq_arr[i]+=freq_arr[i-1];
        }
      
   
        //find the index of each element in the orignal array and put it in output array
        for(int i=n-1;i>=0;i--){
            int idx =freq_arr[arr[i]]-1;
            output[idx]=arr[i];
            freq_arr[arr[i]]--;
      }

      //copy all elements of output to array
      for(int i=0;i<n;i++){
        arr[i]=output[i];
      }
    }    

        public static void main(String[] args) {
        int arr[]={1,4,5,3,2,2,2,5};
        countSort(arr);
        display(arr);
    }
}
