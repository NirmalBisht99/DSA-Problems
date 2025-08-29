import java.util.Scanner;
public class e_countandsumdigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n=sc.nextInt();
        int sum=0;
        int count =0;
        while(n>0){
            int r=n%10;
            sum+=r;
            n/=10;
            count++;
        }
        System.out.println("digits are"+count);
        System.out.println("sum"+sum);
        sc.close();
  }
}
