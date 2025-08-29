// Stack implementation using Linked List

public class lec58_stack_G_byLL { 
  public static class Node {
      int val;
      Node next;

      Node(int val){
        this.val =val;
      }
    }
  public static class LLStack{
      private Node head = null;
      private int size = 0;

      void push(int x){
            Node temp = new Node(x);
            temp.next = head;
            head = temp;
            size++;
      }

      int pop(){
        if(head == null){
          System.out.println("Stack is empty");
          return -1;
        }
        int x = head.val;
        head = head.next;
        return x;
      }

      int peek(){
          if(head == null){
            System.out.println("Stack is empty");
            return -1;
          }
         return  head.val; 
      }

      boolean isEmpty(){
        if(size == 0)  return true;
        return false;
      }
      void displayrev(){
        Node temp =head;
        while (temp!=null) {
          System.out.println(temp.val + " ");
          temp=temp.next;
        }
        System.out.println();
      }

      void displayrec(Node h){
        if(h==null)  return;
        displayrec(h.next);
          System.out.print(h.val  + " ");
      }

      void display(){
        displayrec(head);
        System.out.println();

      }
      int size(){
        return size;
      }


    }
  public static void main(String[] args) {
    LLStack  st = new LLStack();
    st.push(1);
    st.display();
    st.push(2);
    st.display();
    st.push(3);
    st.display();
    st.push(4);
    st.display();
    System.out.println(st.size() );
    st.pop();
    st.display();
  }
}

  
