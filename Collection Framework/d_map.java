import java.util.*;

public class d_map {
  public static void main(String[] args) {
    Map<Integer,String> mp  = new HashMap<>();
    mp.put(3,"Aman");
    mp.put(4,"Rahul");
    mp.put(5,"Naan");
    System.out.println(mp);
    System.out.println(mp.get(4));
    System.out.println(mp.containsKey(4));
    System.out.println(mp.containsValue("Rahul"));
    System.out.println(mp.keySet());
    System.out.println(mp.values());

  }
}
