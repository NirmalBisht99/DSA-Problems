import java.util.Scanner;
class lec27a_PrefixSum_2D {
    static int findSum(int [][] matrix ,int l1 ,int r1 ,int l2,int r2){
        int sum = 0;
        for(int i=l1 ;i<=l2;i++){
            for(int j=r1 ; j<=r2 ; j++){
                sum += matrix[i][j] ; 
            }
        }
        return sum;
    }
    static void findPrefSumMatrix(int [][] matrix){
        int r=matrix.length;
    if(r>0){
    
        int c=matrix[0].length; // find columns in a matrix
        
        for(int i=0 ; i<r ; i++){
            for(int j=1 ; j<c ; j++){
                matrix[i][j] += matrix[i][j-1];
            }
        }
    }
    }
    static int findSum2(int [][] matrix ,int l1 ,int r1 ,int l2,int r2){
        int sum = 0;
        findPrefSumMatrix(matrix);
        for(int i=l1 ;i<=l2;i++){
            // r1 to r2 sum of row i 
            if(r1>=1)
                sum += matrix[i][r2] - matrix[i][r1-1] ;
            else
                sum += matrix[i][r2];
            }
        return sum;
        }
   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no. of rows and columns :");
        int r = sc.nextInt();
        int c = sc.nextInt();
        int [][] matrix = new int[r][c];
        int totalElements = r*c;
        System.out.println("Enter "+ totalElements + "values");
        for(int i=0 ; i<r ;i++){
            for(int j=0 ; j<c ; j++){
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
        System.out.println("Sum is : "+ lec27a_PrefixSum_2D.findSum(matrix ,l1,r1,l2,r2));
        sc.close();
    }
}
