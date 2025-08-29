package ARRAY;
import java.util.Scanner;
public class r_prefix_sum_3 {
    static int findarraysum(int[] arr){
        int totalsum = 0;
        for(int i=0;i<arr.length;i++){
            totalsum +=arr[i];
        }
        return totalsum;
    }
    static boolean equalsumpartition(int [] arr){
        int totalsum=findarraysum(arr);
        int prefsum=0;
        for(int i=0;i<arr.length;i++){
            prefsum +=arr[i];

            int suffsum=totalsum - prefsum;
            if(suffsum == prefsum){
                return true;
            }
        }
        return false;
    }

public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter array size");
    int n = sc.nextInt();
    int arr [] = new int[n];
    System.out.println("Enter the elements");

    for(int i=0 ; i<arr.length ; i++){
        arr[i] =sc.nextInt();
    }  
        

   System.out.println( equalsumpartition(arr));
    sc.close();
}
}
