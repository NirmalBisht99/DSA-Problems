import java.util.Stack;

public class lec58_stack_E {

    public static void pushAtBottom(Stack <Integer> st,int x){
      if(st.size() == 0){
        st.push(x);
        return; 
      }
      int top = st.pop();
      pushAtBottom(st,x);
      st.push(top);
    }
    public static void reverse(Stack <Integer> st){
      if(st.size() == 1)  return;
      int top = st.pop();
      reverse(st);
      pushAtBottom(st  , top);
    } 
   public static void main(String[] args) {
    Stack <Integer> st = new Stack<>();
    st.push(11);
    st.push(12);
    st.push(13);
    st.push(14);
    st.push(15);
    System.out.println(st);
    reverse(st);
    System.out.println(st);
  }
}
