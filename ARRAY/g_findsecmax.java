package ARRAY;

public class g_findsecmax {
    static int findmax(int arr []){
        int max =Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            } 
        }
       return max;
    }
    static void findSecmax(int arr[]){
       int max =  findmax(arr);
       for(int i=0;i<arr.length;i++){
           if(arr[i] == max){
            arr[i]=Integer.MIN_VALUE;
           }   
    }
       int secmax = findmax(arr);
       System.out.println(secmax);
}
    public static void main(String[] args) {
        int arr[]={-1,-2,-3,-4,-5};
        findSecmax(arr);
    }  
}
