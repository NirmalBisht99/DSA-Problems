package ARRAY;

public class k_rorate_array_by_k {
        static void reverse(int [] arr,int i,int j){
            while(i<j){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                i++;
                j--;
            } 
        }

        static void rotateInPlace(int [] arr , int k){
            int n = arr.length;
            k=k%n;
            reverse(arr,0,n-k-1);
            reverse(arr,n-k,n-1);
            reverse(arr,0,n-1);
        }


public static void main(String[] args) {
    int arr [] ={1,2,3,4,5};
    int key=4;
    rotateInPlace(arr, key);
    for(int i=0;i<arr.length;i++){
        System.out.print(arr[i] + " ");
    }
}


// This is not in place rotation

// static int [] rotate(int arr[] , int k){
//     int n = arr.length;
//     k = k % n;
//     int [] ans = new int[n];
//     int j=0;
//     for(int i=n-k;i< n ;i++){
//         ans[j++] = arr[i];
//     }
//     for(int i=0;i<n-k;i++){
//         ans[j++] = arr[i];
//     }
//     return ans;


// }
//     public static void main(String[] args) {
//         int arr [] = {1,2,3,4,5};
//         int k = 3;
//        int  ans[] = rotate(arr,k);

//         for(int i=0;i<ans.length;i++){
//             System.out.print(ans[i] + " ");
//         }

//     }



 }
