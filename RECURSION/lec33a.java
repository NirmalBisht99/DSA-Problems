
public class lec33a {
    static int sum(int n){
        //base case
        if(n >= 0 && n<=9){
            return n;
        }
        //recursive work -> small ans
        int smallAns = sum(n/10);
        //self work
        int ans = smallAns + n%10;
        return ans;
    }
    public static void main(String[] args) {
       int a =65;
       System.out.println(a);
       System.out.println(sum(a));

    }
}
