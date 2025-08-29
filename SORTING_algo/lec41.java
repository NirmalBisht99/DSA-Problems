package SORTING_algo;

public class lec41 {
//     static void bubbleSort(int[] arr){
//         int n = arr.length;
//         for(int i=0 ;i<n-1;i++){
//             for(int j=0;j<n-i-1;j++){
// // considering last i elements are already in sorted manner
//                 if(arr[j]>arr[j+1]){
//                     int temp =arr[j];
//                     arr[j]=arr[j+1];
//                     arr[j+1]=temp;
//                 }
//             }
//         }
//     }
    static void bubbleSort(int[] arr){
        int n = arr.length;
        for(int i=0 ;i<n-1;i++){
            boolean flag = false;
            // flag represent that any swap happened
            for(int j=0;j<n-i-1;j++){
// considering last i elements are already in sorted manner
                if(arr[j]>arr[j+1]){
                    int temp =arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    flag = true;
                }
            }
       
        if(!flag){
            return;
        }
    }
 }

    public static void main(String[] args) {
        int [] arr={5,4,3,2,1};
      bubbleSort(arr);
      for(int i=0;i<arr.length;i++){
      System.out.print(arr[i] + " ");
      }
    }
}
