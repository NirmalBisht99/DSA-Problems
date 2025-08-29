import java.util.Scanner;
public class d_ultatriangular {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the rows");
        int r = sc.nextInt();

        // System.out.println("Enter the columns");
        // int c = sc.nextInt();
        for(int i = 1; i <= r; i++) {   
            for(int j = 1; j <= r+1-i; j++) {
                System.out.print("*");
        }
        System.out.println();
}   sc.close();
}
}  