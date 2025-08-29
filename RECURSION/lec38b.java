public class lec38b {
    static String reverse(String s , int idx){
        // Base Case
        if(idx == s.length() ){
            return " ";
        }
        //Self work
        String smallAns = reverse(s, idx+1);   
        
        //Recursive work
        return smallAns + s.charAt(idx);


    }
    public static void main(String[] args) {
        String s = new String("Nirmal");
       System.out.println( reverse(s, 0)) ;
    }
}
