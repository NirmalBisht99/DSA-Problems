package ARRAY;
import java.util.Scanner;

public class e_sumequalnumber {
static void pairkey(int arr[],int key){
     int sum=0; 
    for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                for(int k=j+1;k<arr.length;k++){
                if(arr[i]+arr[j]+arr[k]==key){
                    System.out.println(arr[i]+" "+arr[j]+" "+ arr[k] );
                    sum++;
                }
}
      }
    }
      System.out.println("SO There are total " + sum + " pairs");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       System.out.println("Enter size of array");
        int  n = sc.nextInt();
        int arr[] = new int[n];

        for(int i=0;i<n;i++){
            System.out.print("Enter the number"+(i+1)+":");
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the key value");
        int key = sc.nextInt();
        pairkey(arr,key);
      
                // else{System.out.println("No pair found");
            // } 
   sc.close();
}
}

