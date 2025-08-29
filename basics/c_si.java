
import java.util.Scanner;
public class c_si {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);  
        System.out.println("Enter Principal Amount:");
        float p=sc.nextFloat();
         System.out.println("Enter Rate:");
        float r=sc.nextFloat();
         System.out.println("Enter the time duration:");
        float t=sc.nextFloat();   
         float si=(p*r*t)/100;
      
   System.out.println("Simple Interest is:"+si); 
sc.close();  }
}
