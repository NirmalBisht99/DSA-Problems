package QUEUE;

import java.util.*;
public class A_basics_stl {
  public static void main(String[] args) {
    ArrayList <Integer> al = new ArrayList<>();

    Stack <Integer> st = new Stack<>();

    Queue <Integer> q1 = new ArrayDeque<>();
   // Queue <Integer> q2 = new LinkedList<>();
    q1.add(1);
    q1.add(2);
    q1.add(3);
    q1.add(4);
    q1.add(5);
    System.out.println(q1);
    q1.remove();
    System.out.println(q1);
    q1.poll();
    System.out.println(q1);
    
    System.out.println(q1.element());
    System.out.println(q1.peek());
    System.out.println(q1.size());
    System.out.println(q1.isEmpty());


  }
}
