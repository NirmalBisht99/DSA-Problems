public class lec57_doubly_LL {
  public static  class Node{
    int data;
    Node next;
    Node prev;
    Node(int data){
      this.data=data;
    }
  }
  public static Node insertAtHead(Node head , int data){
    Node temp = new Node(data);
    temp.next = head;
      head.prev = temp;
      head =temp;
      return head;
    
  }
  public static Node insertAtIdx(Node head,int pos, int data){
    Node s= head;
    for(int i=1;i<=pos-1;i++){
      s=s.next;
    }
    Node r = s.next;;
    Node t = new Node (data);
    s.next = t;
    t.prev =s;
    t.next = r;
    r.prev=t;

      return head;
  }
  public static Node insertAtTail(Node head , int data){
    Node temp =head;
    while(temp.next != null){
      temp=temp.next;
    }
    Node t = new Node(data);
      temp.next = t;
      t.prev =temp;
      return head;
    
  }
  public static void display(Node head){
    Node temp = head;
    while(temp != null){
      System.out.print(temp.data+" ");
      temp=temp.next;
    }
  }
  public static void display2(Node tail){
    Node temp = tail;
    while(temp != null){
      System.out.print(temp.data+" ");
      temp=temp.prev;
    }
  }

  // print by giving random node
  public static void display3(Node random)
   {   Node temp = random;
while(temp.prev != null){
      temp=temp.prev;
}

    while(temp != null){
      System.out.print(temp.data+" ");
      temp=temp.next;
    }

   }
  
  public static void main(String[] args) {
    Node a = new Node(2);
    Node b= new Node(3);
    Node c = new Node(4);
    Node d = new Node(5);
    Node e = new Node(6);

    a.next = b;
    b.next = c;
    c.next = d;
    d.next = e;
    e.next = null;

    a.prev = null;
    b.prev = a;
    c.prev = b;
    d.prev = c;
    e.prev = d;

    display(a);
    System.out.println();
    display2(e);
    System.out.println();
    display3(c);

   Node newHead = insertAtHead(a, 10);
    System.out.println();
    display(newHead);
    
insertAtIdx(a,2,5);
    System.out.println();
    display(a);
  }
}
