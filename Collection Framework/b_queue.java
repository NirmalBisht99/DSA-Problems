import java.util.*;
class b_queue{
  static void QueueExamples(){
    LinkedList<Integer> q = new LinkedList<>();
    q.offer(1);
    q.offer(2);
    q.offer(3);
    System.out.println(q.peek());
  }      
  static void PriorityQueueExamples(){
   PriorityQueue <Integer> pq = new PriorityQueue<>();
   PriorityQueue <Integer> pq2 = new PriorityQueue<>(Comparator.reverseOrder());
    pq.add(10);
    pq.add(5);
    pq.add(2);
    System.out.println(pq.peek());
    System.out.println(pq);
    System.out.println(pq.poll());
    System.out.println(pq.peek());
  }   

  static void DequeExamples(){
      Deque<Integer> dq = new ArrayDeque<>();
      dq.addFirst(1);
      dq.addFirst(2);
      dq.addFirst(3);
      dq.addLast(4);
      dq.addLast(5);
      dq.addLast(6);
      System.out.println(dq);
      System.out.println(dq.peekLast());
      System.out.println(dq.pollFirst());
  }
  public static void main(String[] args) {
    QueueExamples();
    PriorityQueueExamples();
    DequeExamples();
  }
}