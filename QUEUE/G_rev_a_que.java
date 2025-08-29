package QUEUE;

import java.util.*;

class G_rev_a_que {
  public static void main(String[] args) {
    Queue<Integer> q = new ArrayDeque<>();
    q.add(1);
    q.add(2);
    q.add(3);
    q.add(4);
    System.out.println(q);
    Stack<Integer> st = new Stack<>();
    while (q.size() > 0) {
      st.push(q.remove());
    }
    while (st.size() > 0) {
      q.add(st.pop());
    }
    System.out.println(q);
  }

}
