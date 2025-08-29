//Array implementation of stack

public class lec58_stack_F_byArray {
  public static class  Stack {
   private int [] arr = new int[5];
   private int idx=0;

    void push(int x){
      if(isFull()){
        System.out.println("Stack is full");
        return;
      }
        arr[idx] = x;
        idx++;
    }
    int peek(){
      if(idx==0){
        System.out.println("Stack is empty"); 
        return -1;
      }
      return arr[idx-1];  // bcz array begins with 0 indexing

    }
    int pop(){
      if(idx == 0){
        System.out.println("Stack is empty");
        return -1;
      }
        int top = arr[idx-1];
        arr[idx - 1] = 0;
        idx--;
        return top;
    }

    int size(){
      return idx;
    }
    boolean isEmpty(){
      if(size() == 0)
      {
        return true;
      }
      return false;
    }

    boolean isFull(){
      if(idx == arr.length){
        return true;
      }
      else{
        return false;
      }
    }

    void display(){
      for(int i=0;i<=idx-1;i++){
          System.out.print(arr[i] + " ");
      }
      System.out.println();
    }
  }

  public static void main(String[] args) {
    Stack  st = new Stack();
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
