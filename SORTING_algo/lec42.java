package SORTING_algo;

public class lec42 {
    static void selectionSort(int [] arr){
        int n = arr.length;
        for(int i=0;i<=n-2;i++){
            int min_idx=i;
            for(int j=i+1;j<=n-1;j++){
                if(arr[j] < arr[min_idx]){
                    min_idx=j;
                }
            }
            // swap the found minimum element with the current element
            int temp = arr[min_idx];
            arr[min_idx]=arr[i];
            arr[i] =temp;
        
    }
    }
public static void main(String[] args) {
    int [] arr ={7,5,3,1,4};
    selectionSort(arr);
    for(int i=0;i<arr.length;i++)
   System.out.println(arr[i]+ "");
}
}
