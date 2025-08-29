import java.util.Scanner;

public class lec24d_rev_2D_row {
    static void printarray(int[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    static void rev_row(int arr[][]) {
        for (int i = 0; i < arr.length; i++) {
            int k = arr.length - 1;
            for (int j = 0; j < arr[i].length/2; j++) {
                int temp = arr[i][j];
                arr[i][j] = arr[i][k];
                arr[i][k] = temp;
                k--;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[4][4];
        System.out.println("Enter elements : ");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        printarray(arr);
        rev_row(arr);
        printarray(arr);
        sc.close();
    }
}
