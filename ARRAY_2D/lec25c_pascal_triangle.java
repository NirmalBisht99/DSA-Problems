public class lec25c_pascal_triangle {
    static void printMatrix(int [][] arr){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j] + " ");
            }  System.out.println();
        }
    }
    static int [][] pascal(int n){
        int [][] ans = new int[n][];
        for(int i=0 ; i<n ; i++){
            // ith row has i+1 columns
            ans[i] = new int[i+1];
            // 1st and last element of every row is 1
            ans[i][0] = ans[i][i] = 1;

        for(int j=1 ; j<i ; j++){
            ans[i][j] = ans[i-1][j-1] + ans[i-1][j];
        }
        }
        return ans;

    }

}

class Main{
    public static void main(String[] args) {
        int n=5;
        int ans [][] = lec25c_pascal_triangle.pascal(n);
        lec25c_pascal_triangle.printMatrix(ans);
    }
}