package ARRAY;

public class sum_arrayele {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        int i=0;
        int sum=0;
        while(i<arr.length){
            sum=sum+arr[i];
            i++;
        }
        System.out.println(sum);
    }
}
