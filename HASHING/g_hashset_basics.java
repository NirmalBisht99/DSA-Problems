package HASHING;

import java.util.HashSet;

public class g_hashset_basics {
  public static void main(String[] args) {
    HashSet<String> hs = new HashSet<>();
    hs.add("Nirmal");
    hs.add("Bisht");
    hs.add("Nirmal");
    System.out.println(hs);
    System.out.println(hs.contains("Nirmal"));
    System.out.println(hs.size());
    hs.remove("Nirmal");
    System.out.println(hs.contains("Nirmal"));
    System.out.println(hs.size());

   for(String s : hs){
    System.out.println(s);
   }
  }
}
