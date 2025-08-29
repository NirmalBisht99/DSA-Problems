public class Lec56aDelNode {
    
    class Node {
        int data;
        Node next;
        
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    class LinkedList {
        Node head;

        // Method to append a node at the end
        public void append(int data) {
            Node newNode = new Node(data);
            if (head == null) {
                head = newNode;
                return;
            }
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }

        // Method to delete a node by value
        public void deleteNode(int key) {
            if (head == null) return;

            if (head.data == key) {
                head = head.next;
                return;
            }

            Node current = head;
            while (current.next != null && current.next.data != key) {
                current = current.next;
            }

            if (current.next != null) {
                current.next = current.next.next;
            }
        }

        // Method to print the linked list
        public void printList() {
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.data + " -> ");
                temp = temp.next;
            }
            System.out.println("null");
        }
    }

    public static void main(String[] args) {
        Lec56aDelNode outer = new Lec56aDelNode();
        LinkedList list = outer.new LinkedList();
        
        // Creating linked list
        list.append(1);
        list.append(2);
        list.append(3);
        list.append(4);
        list.append(5);

        // Printing the linked list before deletion
        System.out.println("Linked List before deletion:");
        list.printList();

        // Deleting a node
        list.deleteNode(3);

        // Printing the linked list after deletion
        System.out.println("Linked List after deleting 3:");
        list.printList();
    }
}
