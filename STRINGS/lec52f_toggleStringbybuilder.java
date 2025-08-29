import java.util.Scanner;

public class lec52f_toggleStringbybuilder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter string");


        // IN string Builder
        StringBuilder str = new StringBuilder(sc.nextLine());
        System.out.println(str);
        // toggle case
        // PHysiCs -> phYSIcS
        for (int i = 0; i < str.length(); i++) {
            boolean flag = true;
            char ch = str.charAt(i);
            if(ch == ' ') continue;
            int asci = (int) ch;
            if (asci >= 97)
                flag = false;
            if (flag == true) {
                asci += 32;
                char dh = (char) asci;
                str.setCharAt(i,dh);
            } else {
                asci -= 32;
                char dh = (char) asci;
                str.setCharAt(i, dh);
            }
        }
        System.out.println(str);
    }
}
