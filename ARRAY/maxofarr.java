package ARRAY;

public class maxofarr {
    
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        int max=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[max]<arr[i]){
                max=arr[i];
            }

        }
        System.out.println(max);

        int x=3;
        int i=0;
        while(i<arr.length){
            if(arr[i]==x){
                System.out.println("Element found");
                break;
        }
       // else{System.out.println("Element not found");}
        i++;
    }
    }
}
