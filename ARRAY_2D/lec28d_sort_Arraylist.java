import java.util.ArrayList;
import java.util.Collections;

public class lec28d_sort_Arraylist {
    public static void main(String[] args) {
    ArrayList <String> l1 = new ArrayList<>();
    l1.add("Welcome");
    l1.add("to");
    l1.add("my");
    l1.add("ghar");

    System.out.println("Orignal "+ l1);
    Collections.sort(l1);
    System.out.println("Sorted "+ l1);
    Collections.sort(l1 , Collections.reverseOrder());
    System.out.println("Descending "+ l1);
    }
}
