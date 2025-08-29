package ARRAY;

public class i_swapmo {

    public static void swap(int a,int b){
        System.out.println(a);
        System.out.println(b);
        // with temp variable
        // int temp;
        // temp =a ;
        // a=b;
        // b=temp;
 //Without  temp variable
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println(a);
        System.out.println(b);
    }

    public static void main(String[] args) {
        int a=9;
        int b=5;
        swap(a,b);
    }

}
