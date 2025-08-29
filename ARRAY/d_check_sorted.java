package ARRAY;

import java.util.Arrays;

public class d_check_sorted {
    static int[] smallest_largest(int [] arr){
        int [] ans = {arr[0],arr[arr.length-1]};
        return ans;
    }
    static boolean issorted(int [] arr){
        boolean check = true;
    
        for(int i=1;i<arr.length;i++){
            if(arr[i]<arr[i-1]){  //not sorted
                check = false;
                break;
            }
            }  return check;

    }

    public static void main(String[] args) {
        int [] arr={5,4,3,2,1};
        System.out.println(issorted(arr));
        Arrays.sort(arr);
        System.out.println(issorted(arr));
        int [] ans=smallest_largest(arr);
        System.out.println("smallest "+ ans[0]);
        System.out.println("largest "+ ans[1]);

    }
}
