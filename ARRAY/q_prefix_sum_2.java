package ARRAY;
import java.util.Scanner;
public class q_prefix_sum_2 {
    static void printarray(int [] arr){
        for(int i=1;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
    System.out.println();
    }
    static int[] makeprefixsumarray(int [] arr){
        
        for(int i=1;i<arr.length;i++){
            arr[i]=arr[i]+arr[i-1];
        }
        return arr;                           
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] arr = new int[n+1];
        System.out.println("Enter elements:");
        for(int i=1;i<=n;i++){
            arr[i]=sc.nextInt();
        }

        System.out.println("INPUT ARRAY");
        printarray(arr);
        int [] prefsum = makeprefixsumarray(arr);
        System.out.println("pref sum ARRAY");
        printarray(prefsum);
        System.out.println("Enter no. of queries");
        int q = sc.nextInt();
        
        while (q-->0){
            System.out.println("Enter range");
            System.out.print("Enter left");
            int l=sc.nextInt();
            System.out.print("Enter right");
            int r=sc.nextInt();

            int ans = prefsum[r]-prefsum[l-1];
            System.out.println("SUM is" + ans);


        }

        sc.close();
    }
    

}
