package ARRAY;

public class j_revanarr {
 
//     public static int[] revarray(int [] arr){
//         int[] brr = new int[arr.length];
//         int j=0;
//         for(int i=arr.length-1;i>=0;i--){
//             brr[j++]=arr[i];
//         }
//         return brr;
//     }

// public static void main(String[] args) {
//     int [] arr = {1,2,3,4,5};
//     int[] brr = revarray(arr);
//     for(int i=0;i<brr.length;i++){
//         System.out.print(brr[i]+" ");
// }
// }
// }

// reverse an array in-place

public static int[] rev(int[] arr) {
    int n = arr.length;
    for (int i = 0; i < n / 2; i++) {
        int temp = arr[i];
        arr[i] = arr[n - 1 - i];
        arr[n - 1 - i] = temp;
    }
    return arr;
}


public static void main(String[] args) {
    int arr []= {1,2,3,4,5};    
    rev(arr);
    for(int i=0;i<arr.length;i++){
        System.out.print(arr[i]+" ");
}
}
}

