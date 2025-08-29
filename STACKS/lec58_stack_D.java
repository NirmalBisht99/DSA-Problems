import java.util.*;

public class lec58_stack_D {
    public static void disRec(Stack<Integer> st){
      if(st.size() == 0){
        return;
      }
      int top = st.pop();
      disRec(st);
      System.out.println(top + " ");
      st.push(top);
    }
    public static void disRev(Stack<Integer> st){
      if(st.size() == 0){
       return;
      }
      int top = st.pop();
      System.out.println(top + " ");
      disRev(st);
      st.push(top);
    }
 public static void main(String[] args) {
  Stack <Integer> st = new Stack<>();
  Scanner sc = new Scanner(System.in);
  int n;
  System.out.println("Enter no of elements : ");
  n = sc.nextInt();
  System.out.println("Enter the elements: ");
  for(int i=0;i<n;i++){
    int x = sc.nextInt();
    st.push(x);
  }
  System.out.print(st + " ");
   disRec(st);
 disRev(st);
 System.out.println(st + " ");

  

  
  // Stack <Integer> rt = new Stack<>();
  // while(st.size()>0){
  //   rt.push(st.pop());
  // }
  // int a;
  // System.out.println("Enter element to put at bottom");
  // a = sc.nextInt();
  // st.push(a);
  // while(rt.size()>0){
  //   st.push(rt.pop());
  // }




  // int z=st.size();
  // int [] arr = new int[z];
  // for(int i=z-1;i>=0;i--){
  //   arr[i] = st.pop();
  // }

  // for(int i=0 ; i<n ; i++){
  //   System.out.println(arr[i]+" ");
  // }
  // int a = 5;
  //  st.push(a);
  // for(int i=0;i<z;i++){
  //  st.push(arr[i]);
   
  //  }
  
}

  }