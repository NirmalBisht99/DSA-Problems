import java.util.Scanner;
// This is the best approach
class lec27b_PrefixSum_2D {

    static void findPrefSumMatrix(int[][] matrix) {
        // calclate rowise and columnwise
        int r = matrix.length;
        if (r > 0) {
            int c = matrix[0].length; // find columns in a matrix

            for (int i = 0; i < r; i++) {
                for (int j = 1; j < c; j++) {
                    matrix[i][j] += matrix[i][j - 1];
                }
            }
            // Now traverse vertically to calculate columnwise sum
            for (int j = 0; j < c; j++) {
                for (int i = 1; i < r; i++) {
                    matrix[i][j] += matrix[i - 1][j];

                }
            }
        }
    }

    static int findSum3(int[][] matrix, int l1, int r1, int l2, int r2) {
        int ans = 0;
        int sum = 0, up = 0, left = 0, leftup = 0;
        findPrefSumMatrix(matrix);

        sum = matrix[l2][r2];
        if (r1 >= 1)
            left = matrix[l2][r1 - 1];
        if (l1 >= 1)
            up = matrix[l1 - 1][r2];
        if (l1 >= 1 && r1 >= 1)
            leftup = matrix[l1 - 1][r1 - 1];

        ans = sum - up - left + leftup;
        return ans;

    }


    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no. of rows and columns :");
        int r = sc.nextInt();
        int c = sc.nextInt();
        int[][] matrix = new int[r][c];
        int totalElements = r * c;
        System.out.println("Enter " + totalElements + "values");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter boundaries of rectangle ");
        System.out.println("First coordinates : ");
        int l1 = sc.nextInt();
        int r1 = sc.nextInt();
        System.out.println("Second coordinates : ");
        int l2 = sc.nextInt();
        int r2 = sc.nextInt();
        System.out.println("Sum is : " + lec27b_PrefixSum_2D.findSum3(matrix, l1, r1, l2, r2));
        sc.close();
    }
}