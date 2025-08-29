package ARRAY;
import java.util.Scanner;
public class sorted_array {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array:");
        int n = sc.nextInt();
        int arr[]= new int[n];
        for(int i=0;i<n;i++){
            System.out.println("Enter the number"+(i+1)+":");
            arr[i]=sc.nextInt();
        }

        for(int i=0;i<n-1;i++){
            if(arr[i]>arr[i+1]){ //Arrays.sort(arr);
                System.out.println("Array is not sorted");
                    break;
            }
            else{
                System.out.println("Array is sorted");
            }
        
     }
    // int[] ans = {arr[0],arr[arr.length-1]};
    // System.out.println("First and last element are "+ans[0]+" and "+ans[1]);
    sc.close();
}

}