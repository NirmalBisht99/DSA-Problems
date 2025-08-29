package QUEUE;

import java.util.ArrayDeque;
import java.util.Queue;

public class B_display_Queue {
  public static void main(String[] args) {
    Queue <Integer> q = new ArrayDeque<>();
    q.add(1);
    q.add(2);
    q.add(3);
    q.add(4);
    //rear -> 4 3 2 1  -> front
    Queue <Integer> helper = new ArrayDeque<>();
    while(q.size()>0){
      System.err.println(q.peek() + " ");
      helper.add(q.poll());
    }
    while(helper.size()>0){
      q.add(helper.poll());
    }
    System.err.println(q);
    

  }
}
