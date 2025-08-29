package HASHING;
import static java.util.Collections.fill;

import java.util.*;
public class B_most_freq_ele {
  public static void main(String[] args) {
    int arr[] = {10, 10, 20, 30, 20, 10, 10};
    int n = arr.length;
    HashMap<Integer, Integer> mp = new HashMap<>();
    for(int i = 0; i < n; i++){
      if(mp.containsKey(arr[i])){
        mp.put(arr[i], mp.get(arr[i]) + 1);
      }else{
        mp.put(arr[i], 1);
      }
    }
    System.out.println(mp.entrySet());

    int ansKey = -1;
    int maxFreq = 0;

    // for(var e : mp.entrySet()){
    //   if(e.getValue() > maxFreq){
    //     maxFreq = e.getValue();
    //     ansKey = e.getKey();
    //   }

    // }
    // System.out.println(ansKey);

    for(var key : mp.keySet()){
      if(mp.get(key) > maxFreq){
        maxFreq = mp.get(key);
        ansKey = key;
      }
    }

    System.out.println(ansKey);
  }
}