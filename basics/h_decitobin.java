import java.util.Scanner;

public class h_decitobin {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int deci_num=sc.nextInt();
        int ans=0;
        int pw=1;
        while(deci_num>0){
        int p=deci_num % 2;
        ans+=(p*pw);
        
        pw*=10;
        deci_num/=2;
        }
    System.out.print(ans);
    sc.close();
    }
    
}
                              