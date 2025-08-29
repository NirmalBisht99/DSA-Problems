package SORTING_algo;

public class lec47b {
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
    static void countSort(int [] arr,int place){
        int n=arr.length;
        int [] output = new int[n];  
         int [] freq_arr = new int[10];  
         for(int i=0;i<arr.length;i++){ // Make freq array
            freq_arr[(arr[i]/place)%10]++;
         }

         // Make pref sum array of freq_arr
        for(int i=1;i<freq_arr.length;i++){
            freq_arr[i]+=freq_arr[i-1];
        }
      
     //find the index of each element in the orignal array and put it in output array
        for(int i=n-1;i>=0;i--){
            int idx =freq_arr[(arr[i]/place)%10]-1;
            output[idx]=arr[i];
            freq_arr[(arr[i]/place)%10]--;
      }

      //copy all elements of output to array
      for(int i=0;i<n;i++){
        arr[i]=output[i];
      }
    }   
    static void radixSort(int [] arr){
        int max =findMax(arr);
    
        //apply count sort to sort elements baaced on their place value
        for(int place=1;max/place>0;place*=10){
            countSort(arr,place);
        }
    }
    public static void main(String[] args) {
        int arr[]={101,123,75,3232,33};
        radixSort(arr);
        display(arr);
    }
}  
