package QUEUE;

import java.util.*;

public class H_Interleave_queue {
  public static void main(String[] args) {
    Queue <Integer> q = new ArrayDeque<>(); 
    q.add(1);
    q.add(2);
    q.add(3);
    q.add(4);
    q.add(5);
    q.add(6);
    q.add(7);
    q.add(8);
    int n=q.size();
    System.out.println(q);
    Stack <Integer> st = new Stack<>();
    for(int i=0;i<(n/2);i++){
      st.push(q.remove());
    }// 5 6 7 8
    System.out.println(q);
    while(st.size()>0){
      q.add(st.pop());
    } //5 6 7 8 4 3 2 1
    System.out.println(q);
    for(int i=0;i<(n/2);i++){
      st.push(q.remove());
    } // 4 3 2 1
    System.out.println(q);
    while(st.size()>0){
      q.add(st.pop());
      q.add(q.remove());
    } // 8 4 7 3 6 2 5 1
    System.out.println(q);
    while(q.size()>0){
      st.push(q.remove());
    }
    System.out.println(q);
    while(st.size()>0){
      q.add(st.pop());
    }


    System.out.println(q);


  }
}
