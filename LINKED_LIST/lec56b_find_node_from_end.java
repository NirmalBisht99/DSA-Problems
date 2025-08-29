
public class lec56b_find_node_from_end {
  public static void display(Node head){
    Node temp = head;
    while(temp != null){
      System.out.print(temp.data+" ");
      temp=temp.next;
    }
  }

  public static Node nthNode(Node head , int n){
    int size=0;
    Node temp =head;
    while(temp != null){
      size++;
      temp=temp.next;
    }
     int m = size-n+1;
    temp=head;                             
     for(int i=1;i<=m-1;i++){
        temp=temp.next;
     }
     return temp;
  }



  public static Node OnePass(Node head ,int n){
    Node slow=head;
    Node fast=head;
    for(int i=1;i<=n;i++){
      fast=fast.next;
    }
    while(fast != null){      
      slow=slow.next;
      fast=fast.next;
    }
    return slow;
  }
  public static Node removeFromEnd(Node head ,int n){
    Node slow=head;
    Node fast=head;
    for(int i=1;i<=n;i++){
      fast=fast.next;
    }
    if(fast==null){
      head=head.next;
      return head;
    }
    while(fast.next != null){      
      slow=slow.next;
      fast=fast.next;
    }
    slow.next=slow.next.next;
     return head;
  }


  public static class Node {
    int data;
    Node next;
    
    Node(int data){
      this.data=data;
    }
  }
  public static void main(String[] args) {
    Node a = new Node(1);
    Node b = new Node(2);
    Node c = new Node(3);
    Node d = new Node(4);
    Node e = new Node(5);
    Node f = new Node(6);
    a.next = b;
    b.next = c;
    c.next = d;
    d.next = e;
    e.next = f;
    // Node temp = nthNode(a,2);
    // System.out.println(temp.data);

    // Node temp = OnePass(a,1);
    // System.out.println(temp.data);
    
    removeFromEnd(a,6);
    display(a);
System.out.println();
    a= removeFromEnd(a,6);
    display(a);
  }
}

