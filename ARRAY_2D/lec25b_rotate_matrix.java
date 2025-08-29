class lec25b_rotate_matrix{
    static void printMatrix(int [][] arr){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j] + " ");
            }  System.out.println();
        }
    }
    
    static void transpose(int[][] arr) {
        for (int i = 0; i < arr.length; i++) {
           // for (int j = i; j < arr[i].length; j++) {
           for (int j = 0; j < i; j++) {
                int temp =arr[i][j];
                arr[i][j]=arr[j][i];
                arr[j][i]=temp;
            }
        }
        printMatrix(arr);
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
    
    static void rotate(int [][] arr){
        System.out.println("Transposed array");
        transpose(arr);
        rev_row(arr);
       
    }
}


class Main{
    public static void main(String[] args) {
        int [][] arr ={{1,2,3},{4,5,6},{7,8,9}};
        System.out.println("Input Matrix");
        lec25b_rotate_matrix.printMatrix(arr);
        
        lec25b_rotate_matrix.rotate(arr);
        
        System.out.println("Rotation of matrix ");
        lec25b_rotate_matrix.printMatrix(arr);
        
    }
}