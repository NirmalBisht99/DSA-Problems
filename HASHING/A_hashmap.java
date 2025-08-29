package HASHING;
import java.util.*;

public class A_hashmap {
  static void HashMapMethods(){
    Map<String , Integer> mp = new HashMap<>();
    mp.put("gfg", 10);
    mp.put("ide", 20);
    mp.put("courses", 30);

    System.out.println(mp.get("gfg"));
    System.out.println(mp.get("g"));
    
    mp.put("gfg", 49);
    System.out.println(mp.get("gfg"));

    mp.remove("gfg");
    System.out.println(mp.get("gfg"));
    System.out.println(mp.remove("ram"));

    System.out.println(mp.containsKey("ide"));
    System.out.println(mp.containsKey("gfg"));

    if(!mp.containsKey("yash")){
    mp.put("yash", 32);
    }
    mp.putIfAbsent("ysh", 33);
   System.out.println(mp);
   System.out.println(mp.entrySet());
   System.out.println(mp.keySet());
   System.out.println(mp.values());

    for(String k : mp.keySet()){
  System.out.printf("Age of %s is %d\n",k,mp.get(k));
    }
    System.out.println();
    //  for(Map.Entry<String , Integer> e : mp.entrySet()){
    //    System.out.printf("Age of %s is %d\n"+e.getKey()+e.getValue());
    //  }
    //  for(var e : mp.entrySet()){
    //   System.out.printf("age of %s is %d\n" , e.getKey() , e.getValue());
    //  }
  }
  public static void main(String[] args) {
    HashMapMethods();
  }
}
