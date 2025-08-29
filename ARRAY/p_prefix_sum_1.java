package ARRAY;
import java.util.Scanner;

public class p_prefix_sum_1 {
    static void printarray(int [] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
    System.out.println();
    }

    // static int[] makePrefixSumArray(int[] arr){
    //     int n=arr.length;
    //     int [] pref = new int[n];
    //     pref[0]=arr[0];
    //     for(int i=1;i<n;i++){
    //         pref[i]=pref[i-1]+arr[i];
    //     }
    //     return pref;
    
    static int[] makePrefixSumArray(int[] arr){
        int n=arr.length;
        for(int i=1;i<n;i++){
            arr[i]=arr[i-1]+arr[i];
        }
        return arr;


    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size");
        int n=sc.nextInt();
        int [] arr = new int[n];
        System.out.println("Enter "+n+"elements");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Input array");
        printarray(arr);

    //    int [] pref = makePrefixSumArray(arr);
    //     System.out.println("Answer array");
    //     printarray(pref);

       makePrefixSumArray(arr);
        System.out.println("Answer array");
        printarray(arr);



        sc.close();
    }
        
    }
    

