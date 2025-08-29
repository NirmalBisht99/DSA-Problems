
import java.util.Scanner;

public class lec_24b_2D_matrix_add {
    static void printMatrix(int [][] x){
        for(int i=0;i<x.length;i++){
            for(int j=0;j<x[i].length;j++){
                System.out.println(x[i][j]);
            }
        }
    }
    static void add(int[][] a,int r1,int c1,int [][]b,int r2,int c2){
        if(r1 != r2 ||  c1 != c2){
            System.out.println("Addition not possible");
            return;
        }
        int[][] sum = new int[r1][c1];
        System.out.println("Sum is");
            for(int i=0;i<r1;i++){
                for(int j=0;j<c1;j++){
                    sum[i][j] = a[i][j] + b[i][j];
                }
            }
            printMatrix(sum);
    }
    public static void main(String[] args){
     Scanner sc = new Scanner(System.in);
     System.out.println("Enter rows and columns of matrix 1");
     int r1=sc.nextInt();
     int c1=sc.nextInt();
     int [][] a = new int [r1][c1];
     System.out.println("Enter elements of 1st matrix");
     for(int i=0;i<r1;i++){
         for(int j=0;j<c1;j++){
             a[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter rows and columns of matrix 2");
        int r2=sc.nextInt();
        int c2=sc.nextInt();  
     int [][] b = new int[r2][c2];
     System.out.println("Enter elements of 2nd matrix");
     for(int i=0; i<r2;i++){
        for(int j=0;j<c2;j++){
            b[i][j] = sc.nextInt();
        }
    }
    add(a,r1,c1,b,r2,c2);
    sc.close();
    }
}
