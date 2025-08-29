package HASHING;

import java.util.HashSet;

public class h_longest_consecutive {
  static int longest_consecutive(int[] nums){
    HashSet <Integer> st = new HashSet<>();
    for(int num : nums){
      st.add(num);
    }
    int maxStreak=0;
    for(int num : st){
      if(!st.contains(num-1)){ // num is starting point
        int currNum =  num;
        int currStreak = 1;  // length of current sequence
        while(st.contains(currNum+1)){
            currStreak++;
            currNum++;  
        }
      maxStreak = Math.max(maxStreak,currStreak);
    }
  }
  return maxStreak;
}

  public static void main(String[] args) {
    int arr[]= {99,100,1,4,200,1,2,2,3};
   System.out.print(longest_consecutive(arr));
  }
}


