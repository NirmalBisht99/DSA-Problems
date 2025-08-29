package HASHING;

import java.util.HashMap;

public class f_largest_subarray {
  static int max(int [] arr , int n){
    HashMap<Integer,Integer> mp = new HashMap<>();
    int max_length = 0;
    int pref_Sum = 0;
    //    (prefix_sum,index)
    mp.put(0,-1);
    for(int i=0;i<arr.length;i++){
      pref_Sum += arr[i];
      if(mp.containsKey(pref_Sum)){
        max_length = Math.max(max_length,i-mp.get(pref_Sum));
      }
      else{
        mp.put(pref_Sum, i);
      }
  
    }
    return max_length;
  
  
  }
public static void main(String[] args) {
  int [] arr = {15,-2,2,-8,1,7,10,-25};
  
  System.out.println(max(arr, 0));
 

}
}
