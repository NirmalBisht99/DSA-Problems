
import java.util.Scanner;
class b_takinginput{
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.print("Enter a number:");
int num_1=sc.nextInt();
System.out.print("Enter name:");
String name=sc.nextLine();
char ch= sc.next().charAt(2);  
System.out.println ("Number is:"+num_1);
System.out.println("Name is :" + name);
System.out.println("Character is :" + ch);
 sc.close();
    }
}                                   