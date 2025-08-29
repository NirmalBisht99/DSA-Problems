package ARRAY;
import java.util.Scanner;
public class l_query_frequency {
    
    static int [] makeFreqArray(int [] arr){
        int[] freq = new int[100005];

        for(int i=0;i<arr.length;i++){
            freq[arr[i]]++;
        }
        return freq;
    }

    public static void main(String[] args) {
        int [] arr={1,2,3,4,5};
        Scanner sc = new Scanner(System.in);
        int [] freq = makeFreqArray(arr);
            System.out.println("Enter no. of queries");
            int q = sc.nextInt();
        
        while(q>0){
            System.out.println("Enter number to be searched :");
            int x=sc.nextInt();
            if(freq[x]>0){
                System.out.println("Yes");
            }
            else{
                System.out.println("No");
            }
            q--;
        }
    sc.close();
}
}
