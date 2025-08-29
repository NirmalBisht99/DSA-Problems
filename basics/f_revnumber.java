import java.util.Scanner; 
public class f_revnumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number:");
        int n=sc.nextInt();
        int rev=0;
        while(n>0){
           int r=n%10;
           rev=r+(rev*10);
           n/=10;
        }
        System.err.println("Reversed number is"+rev);
    sc.close();                          
    }
}
