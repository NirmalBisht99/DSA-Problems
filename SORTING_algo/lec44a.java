package SORTING_algo;

public class lec44a {
    static void sortZeroes(int [] arr){
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            boolean flag =false;
            for(int j=0;j<n-i-1;j++){
                if(arr[j]==0 && arr[j+1]!=0){
                    int temp = arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    flag=true;
                }
            }
            if(flag != true)
             return;
        }
    }
    public static void main(String[] args) {
        int [] arr= {9,0,3,6,0,4,0,6,8,0};
        sortZeroes(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
    }
}
