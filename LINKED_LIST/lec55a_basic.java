public class lec55a_basic {
    // displaying of Linked List
    public static void display(Node head){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
    //Recursive displaying of Linked List
    public static void displayr(Node head){
        if(head == null){
            return;
        }
        System.out.print(head.data + " ");
        displayr(head.next);
    }
    // Length of Linked List
    public static int length(Node a){
        int count =0;
        while(a!=null){
            count ++;
            a=a.next;

        }return count;
    }


    public static class Node {
        int data;  // value
        Node next; //address of next node  
        Node(int data) {
            this.data = data;
        }
        }

    
    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);
        Node f = new Node(6);
     // 1 2 3 4 5 6

    // Linking datas
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        // f by default points to null
        
        // System.out.println(a.data);
        // System.out.println(a.next.data);
        // System.out.println(a.next.next.data);
        // System.out.println(a.next.next.next.data);
        // System.out.println(a.next.next.next.next.data);
        // System.out.println(f);                                                                               
        // System.out.println(f.next);
        // System.out.println(a.next.data);
        
        
        // Displaying a Linked List
        display(a);               
        displayr(a); 
        System.out.println();

        // To find length of a Linked List
        System.out.println(length(a));
    

         }
    
    }




