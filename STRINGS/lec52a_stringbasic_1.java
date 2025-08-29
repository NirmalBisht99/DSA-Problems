 import java.util.*;

public class lec52a_stringbasic_1 {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

        // String str = sc.next();
        // System.out.println(str);

        // String s = sc.nextLine();
        // System.out.println(s);
        
        // String str = "Hello";
        // int len = str.length();
        // System.out.println(len);
        // char ch = str.charAt(4);
        // System.out.println(ch);
        // int idx = str.indexOf('e');
        // System.out.println(idx);
 
        String a ="Hello";
        String b ="Xello";
        System.out.println(a.compareTo(b));
       
        String str ="Physics ";
        String  gtr ="Wallah";
        System.out.println(str.contains("allah  "));
        System.out.println(str.startsWith("Phy"));
        System.out.println(str.endsWith("Phy"));
        System.out.println(str.concat(gtr));
          




    }
}
