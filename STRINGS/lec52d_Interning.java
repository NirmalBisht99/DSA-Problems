public class lec52d_Interning{
    public static void main(String[] args) {
     String s ="hello";
     String x="hello";
     String y = "hello";
     System.out.println(s==x);
     System.out.println(s==y);
     System.out.println(s.equals(y));
     System.out.println(s.equals(x));
    }
    
}