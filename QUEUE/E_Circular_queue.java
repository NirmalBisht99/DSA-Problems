package QUEUE;

public class E_Circular_queue {
  public static class Circu_queue {
    int front = -1;
    int rear = -1;
    int size =0;
    int n=8;
    int[] arr = new int[n];

    public void add(int val) throws Exception{
     if(size == n){
     throw new Exception("Queue is full");   
      } 
      else if(size == 0){
        front=rear=0;
        arr[0] = val;
      }
      else if(rear<n-1){
        arr[++rear] = val;
      }
      else if(rear == n-1){
        rear = 0;
        arr[0] = val;
      }
        size++;
    }

    public int peek() throws Exception{
      if(size == 0){
         throw new Exception("Queue is Empty");
      }
     else  return arr[front];
    }
    
    public int remove() throws Exception{
      if(size == 0 ){
        throw new Exception("Queue is Empty");
      }
      else if(front == n-1){
        int val=arr[front];
        front = 0;
        size--;
        return val;
      }
      else{
        int val = arr[front];
        front++;
        size--;
        return val;
      }
    }
    public void display(){
      if(size == 0){
        System.out.println("Queuue is empty");
      }
     else if(front<=rear){
        for(int i=front;i<=rear;i++){
            System.out.println(arr[i]);
        }
      }
      else { //  rear<front
        for(int i=front;i<n;i++){
            System.out.print(arr[i] + " ");
        }
        for(int i=0;i<=rear;i++){
            System.out.print(arr[i] + " ");
        }
      }
      System.out.println();
    }
  }
  public static void main(String[] args) throws Exception{
    Circu_queue q = new Circu_queue();
    q.display();
    q.add(1);
    q.add(2);
    q.add(3);
    q.add(4);
    q.display();
    q.remove();
    q.remove();
    q.display();
  }
}
