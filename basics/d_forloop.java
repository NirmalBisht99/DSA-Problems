
import java.util.Scanner;
class d_forloop{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
    System.out.println("Enter the number"); 
    int n = sc.nextInt();
    for(int i=1 ; i<=n ;){
        System.out.println(i);
        i++;
        sc.close();
    }
}
}