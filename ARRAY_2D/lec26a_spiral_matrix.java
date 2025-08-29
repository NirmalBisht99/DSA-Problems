public class lec26a_spiral_matrix {
    static void printMatrix(int [][] arr){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j] + " ");
            }  System.out.println();
        }
    }
    static void printSpiralOrder(int [][] matrix ,int r , int c){
        int topRow = 0 , bottomRow =r-1 , leftCol = 0 , rightCol =c-1;
        int totalelements = 0;
        while (totalelements < r*c){
            // toprow -> leftcol to rightcol
            for(int j=leftCol ; j<=rightCol && totalelements<r*c ;j++){
                System.out.print(matrix[topRow][j]+ " ");
                totalelements++;
            }
            topRow++;
            // rightcol -> toprow to bottomrow
            for(int i = topRow ; i<= bottomRow && totalelements < r*c ; i++){
                System.out.print(matrix[i][rightCol] + " ");
                totalelements++;
            }
            rightCol--;
            // bottomrow -> rightcol to leftcol
            for(int j=rightCol ; j>= leftCol && totalelements<r*c ; j-- ){
                System.out.print(matrix[bottomRow][j] + " ");
                totalelements++;
            }
            bottomRow--;
            // leftcol -> bottomrow to toprow
            for(int i=bottomRow ; i>= topRow && totalelements<r*c;i--){
                System.out.print(matrix[i][leftCol] + " ");
                totalelements++;
            }
            leftCol++;
        }
    }
    public static void main(String[] args) {
        int [][] arr = {{1,2,3,4},{5,6,7,8},{9,10,11,12}};
        System.out.println("Input Matrix");
        printMatrix(arr);

        System.out.println("Spiral order");
        printSpiralOrder(arr, 3, 4);
    
    }
}
