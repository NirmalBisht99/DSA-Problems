
public class lec34b {
    static int seriessum(int n){
        if(n==0){
            return 0;
        }
        if(n%2==0){
           return seriessum(n-1) - n;
        }
        return seriessum(n-1) + n;
    }
    public static void main(String[] args) {
        int a=10;
        System.out.println(seriessum(a));
    }
}
