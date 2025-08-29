import java.util.Scanner;
 class g_bintodeci {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int bin_num=sc.nextInt();
        int ans=0;
        int pw=1;
        while (bin_num>0) {
            int udigit=bin_num%10;
            ans+=(udigit*pw);
            bin_num/=10;
            pw*=2;   
        }
        System.out.println(ans);
        sc.close();
    }
}
