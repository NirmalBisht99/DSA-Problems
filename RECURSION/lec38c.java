public class lec38c {
        static boolean isPalindrome(String s , int l , int r){
            // Base Case
           if(l>=r){
            return true;
           }
           //Self + recursive work
           return (s.charAt(l) == s.charAt(r) && isPalindrome(s, l+1,r-1));
        }
        public static void main(String[] args) {
            String s = new String("NimmiN");
            int n=s.length();
            if(isPalindrome(s, 0,n-1)){
            System.out.println("Palindrome");
           } 
           else{
            System.out.println("Not Palindrome");
           }
        }
    }
    

