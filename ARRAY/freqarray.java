package ARRAY;
import java.util.Scanner;

public class freqarray {
    static void main(String[] args) {
        int arr [] = new int[5];
        int count = 0;
        
        Scanner sc= new Scanner(System.in);
        for(int i=0;i<arr.length;i++){
            System.out.println("Enter the number" + (i+1)+":");
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the number to be searched:");
        int x = sc.nextInt();

        for(int i=0;i<arr.length;i++){
            if(arr[i]==x){
                count++;
            }
        }
        System.out.println(count);

        int lastidx= -1 ;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==x){
                lastidx=i;
            }
        }
        System.out.println(lastidx);

        int greatthanx=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>x){
                greatthanx++;
            }
        }
        System.out.println(greatthanx);
        sc.close();
    }
}
