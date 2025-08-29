
import java.util.Scanner;
public class dowhileloop {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int n;

        do{
            System.out.println("Enter the number");
             n = sc.nextInt();
            System.out.println(n);
        }while(n!=0);
        sc.close();    
    }
    
}
