import java.util.Arrays;
import java.util.Scanner;
public class c_takinginput {

    static void countOccurences(int [] arr,int x){
        int count=0;
        int lastIndex=-1;
        for(int i=0;i<arr.length;i++){
                if(x==arr[i]){
                    count++;
                    lastIndex=i;
                }
            }System.out.println("Last Index is:"+lastIndex);
            System.out.println("No. of occurences are: "+count);

    }

    static void changearray(int[] arr){
        for(int i=0;i<arr.length;i++){
            arr[i]=0;
        }
    }
    static void printarray(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        } 
        System.out.println();
    }
    public static void main(String[] args) {
        int arr [] = new int[5];
        Scanner sc = new Scanner(System.in);
        for(int i=0;i<arr.length;i++){
            System.out.println("Enter the number" + (i+1)+":");
            arr[i] = sc.nextInt();
        }
   printarray(arr);

   // int[] arr2 = arr;// shallow copy
    int [] arr2 = arr.clone(); // Deep copy

    int [] a = Arrays.copyOfRange(arr,2,4);
    printarray(arr2);
    arr2[0]=0;
    arr2[3]=0;
    printarray(arr);
    printarray(arr2);

    changearray(arr2);
    printarray(arr);
    printarray(arr2);

    printarray(a);
    countOccurences(arr,5);
   // printarray(arr3);
    sc.close();
}
}