
public class b_types_of_array {

    public static void main(String[] args) {
    // int arr [] = new int [5];  //1D
    // System.out.println(arr.length);

     int [] arr={1,2,3,4,5};
    // 1D array printing methods
    for(int i=0 ;i<arr.length;i++){
        System.out.println(arr[i]);
    }
    
    for(int age : arr){
        System.out.println(age);
    }
    int i=0;
    while(i<arr.length){
        System.out.println(arr[i]);
        i++;
    }


    // int brr [][] = new int [5][5]; //2D
    // System.out.println(brr.length);

    int [][] brr ={{1,2},{3,4},{1,6}};
    //printing 2D array
    for( i=0 ;i<brr.length;i++){
        for(int j=0;j<brr[i].length;j++){
            System.out.println(brr[i][j]);                  
        }
    }
    //    int crr[][][] = new int[5][3][2];  //3D
    // int [][][] crr = {{{1,2},{3,4}},{{4,7},{1,6}},;
    


    
     //multi dimensional array

}
    }


