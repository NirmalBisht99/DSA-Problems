import java.util.*;

public class a_LIST {
  static void ArrayListExamples() {
    ArrayList<Integer> al = new ArrayList<>();
    al.add(1);
    al.add(2);
    al.add(3);
    al.add(4);
    System.out.println(al);
    al.get(1);
    al.get(2);
    System.out.println(al.get(1));
    al.set(2, 21);
    System.out.println(al);
    System.out.println(al.contains(21));

  }

  static void LinkedListExamples() {
    LinkedList<Integer> l = new LinkedList<>();
    l.add(1);
    l.add(2);
    l.add(3);
    l.add(4);
    System.out.println(l);
  }
  static void StackExamples() {
    Stack<Integer> st = new Stack<>();
  st.push(1);
  st.push(1);
  st.push(1);
    System.out.println(st);
  }

  public static void main(String[] args) {
    ArrayListExamples();
    LinkedListExamples();
    StackExamples();

  }
}
