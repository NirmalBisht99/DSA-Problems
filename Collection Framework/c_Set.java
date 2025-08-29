import java.util.*;
public class c_Set {
  static void setExamples(){

  }
  public static void main(String[] args) {
   //  HashSet <Integer> st = new HashSet<>();
   // LinkedHashSet <Integer> st = new LinkedHashSet<>();
  TreeSet <Integer> st = new TreeSet<>();
    st.add(1);
    st.add(3);
    st.add(2);
    System.out.println(st);
    st.add(1);
    st.add(2);
    System.out.println(st);
    st.remove(2);
    System.out.println(st.contains(1));
    System.out.println(st.size());

  }
}
