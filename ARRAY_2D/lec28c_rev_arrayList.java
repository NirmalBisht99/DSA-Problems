import java.util.ArrayList;

// or you can also use Collections.reverse(list) to reverse the list
public class lec28c_rev_arrayList {
    static void revList(ArrayList<Integer> l) {
        int i = 0, j = l.size() - 1;
        while (i < j) {
            int temp = Integer.valueOf(l.get(i));
            l.set(i, l.get(j));
            l.set(j, temp);
            i++;
            j--;
        }
    }

    public static void main(String[] args) {
        ArrayList<Integer> l = new ArrayList<Integer>();
        l.add(1);
        l.add(2);
        l.add(3);
        l.add(4);
        l.add(5);
        System.out.println(l);
        revList(l);
        System.out.println("Reversed List " + l);

    }
}
