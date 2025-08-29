package RECURSION;
//Factorial of a number
public class lec32a {
    static int fact(int n){
        if(n==1){
            return 1;
        }
        return n * fact(n-1);

    }
    public static void main(String[] args) {
        int n=6;
        System.out.println("The factorial is "+fact(n));

    }
    
}
