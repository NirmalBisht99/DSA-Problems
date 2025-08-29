public class lec55b_insertion {
public static class Node{
    int data;
    Node next;
Node(int data){
    this.data=data ;
}
}
public static void insertAtEndbyhead(Node head , int val){
    Node temp = new Node(val);
    Node t = head;

    while (t.next != null){
        t=t.next;
    }
    t.next = temp;

}
public static class linkedlist{
    Node head = null;
    Node tail = null;
    int size=0;
    void insertAtBegin(int val){
        Node temp = new Node(val);
        if(head == null){
      //    insertAtEnd(val);
      //          or
            head = tail = temp;
        }
        else{
         temp.next = head;
         head =temp;
           
        } 
        size++;
    }
    void insertAtIndex(int idx ,int val){
        Node temp = head;
        Node t = new Node(val);
        if(idx==0){
            insertAtBegin(val);
            return;
        }
        if(idx<0 || idx>size){  
            System.out.println("Wrong index given");
        }
       int count=0;
        while(count<idx-1){
            temp=temp.next;
            count++;
        }
        t.next = temp.next;
        temp.next = t;
        size++;
    }
    void insertAtEnd(int val){
        Node temp = new Node(val);
        if(head == null){
            head = temp;
        }
        else{
        tail.next = temp;
    }
    tail=temp;
    size++;
    }
    void display(){
        Node temp = head;
    while (temp != null) {
        System.out.print(temp.data + " ");
         temp = temp.next;  
    }
    
    }

    void getelement(int index){
        Node temp = head;
        int i;
        for(i=0 ;i<index ; i++){
            temp = temp.next;
        }
                System.out.println(temp.data);

            }
        
    

}
    public static void main(String[] args) {
      linkedlist ll = new linkedlist();
      ll.insertAtEnd(1);
      ll.insertAtEnd(2);
      ll.insertAtEnd(3);
      ll.insertAtEnd(4);
      ll.insertAtEnd(5);
      //   ll.display();
      ll.insertAtBegin(1);
      ll.insertAtBegin(2);
      ll.insertAtBegin(3);
      ll.display();
      System.out.println();
      ll.insertAtIndex(5,124);
      ll.display();
      System.out.println();
      ll.getelement(3);
      System.out.println(ll.size);
      ll.insertAtEnd(434);
      System.out.println();
      ll.display();
    }
}
