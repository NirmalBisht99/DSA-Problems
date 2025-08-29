
import java.util.Scanner;
public class f_arraymanipulation {
    static void checkrepeat(int arr[]){
    for(int i=0;i<arr.length;i++){
        for(int j=i+1;j<arr.length;j++){
            if(arr[i] == arr[j]){
                arr[i]=-1;                   
                arr[j]=-1;
            }
            }
    }
    for(int i=0;i<arr.length;i++){
        if(arr[i] >0 ){
            System.out.println("This the element with no repeatetion"+arr[i]);
        }
    }
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size of array");
        int n = sc.nextInt();
        int [] arr = new int[n];

        for(int i=0;i<n;i++){
            System.out.println("Enter the number "+(i+1));
            arr[i] = sc.nextInt();
        }

        checkrepeat(arr);
        System.out.println(Integer.MIN_VALUE);
        System.out.println(Integer.MAX_VALUE);
        sc.close();
    }
}
