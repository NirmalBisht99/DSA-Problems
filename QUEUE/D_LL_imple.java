package QUEUE;

import QUEUE.C_array_imple.queueA;

public class D_LL_imple {
  public static class Node{
    int val;
    Node next;
    Node (int val){
      this.val = val;
    }
  }
  public static class queueLL{
    Node head = null;
    Node tail =null;
    int size = 0;
    public void add(int x){
      Node temp = new Node(x);
      if(size == 0 ){
        head = tail = temp;
      }
      else{
        tail.next = temp;
        tail=temp;
      }
      size++;
    }
    public int peek(){
      if(size == 0){
        System.out.println("Queuue is empty");
        return -1;
      }
       return head.val;
    }
    public int remove(){
      if(size ==0 ){
      System.out.println("Queue is empty");
      return -1;
      }
      int y = head.val;
      head=head.next;
        size--;
      return y;
    }

    public void display(){
      Node temp = head;
      while(temp != null){
        System.out.println(temp.val + " ");
        temp = temp.next;
      }
      System.out.println();
    }

  }
  public static void main(String[] args) {
      queueLL  q = new queueLL();
    q.display();
    q.add(1);
    q.add(2);
    q.add(3);
    
    q.display();
    q.remove();
    q.display();
    System.out.println(q.peek());

  }
}
