
import java.util.Scanner;
class lec_24a_basics{
    static void printArray(int [][] brr){
        for(int i=0;i<brr.length;i++){
            for(int j=0;j<brr[i].length ; j++){
                System.out.print(brr[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

         int [] [] arr = new int[3][2];
         //int [][] brr = {{1,2},{3,4},{5,6}};

         System.out.println("Enter elements");

         for(int i=0;i<arr.length;i++){
             for(int j=0;j<arr[i].length;j++){
                 arr[i][j] = sc.nextInt();
             }
         }
         printArray(arr);
         sc.close();
    }
}