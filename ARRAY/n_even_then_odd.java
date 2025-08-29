package ARRAY;

public class n_even_then_odd {
    static void sort_even_odd(int arr [] ){
        int i=0;
        int j=arr.length-1;
        while(i<j){
            if(arr[i]%2 != 0 && arr[j]%2==0){
               int temp=arr[i];
               arr[i]=arr[j];
               arr[j]=temp;
                i++;
                j--;
            }
            if(arr[i]%2==0){
                i++;
            }
            if(arr[j]%2 != 0){
                j--;
            }
        }

    }
    public static void main(String[] args) {
        int [] arr ={1,2,3,4,5};
        sort_even_odd(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+ " ");
        }
    }
}
