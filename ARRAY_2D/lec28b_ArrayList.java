import java.util.ArrayList;
public class lec28b_ArrayList {
    public static void main(String[] args) {
      ArrayList<Integer> l1 = new ArrayList<>();  
    //  ArrayList<Boolean> l2 = new Arraylist<>();
    //  ArrayList<Float> l3 = new Arraylist<>(); 
     
     // add an element
     l1.add(43);
     l1.add(6);
     l1.add(121);
     l1.add(1);

     //get an element at index i
     System.out.println(l1.get(2));
     System.out.println();

    //print with loop
    for(int i=0;i<l1.size();i++){
        System.out.println(l1.get(i));  
    }
    System.out.println();

    //printing arraylist directly
    System.out.println(l1);
    System.out.println();

    //adding an elment at i th index
    l1.add(2, 4);
    System.out.println(l1);

    //modifying element at a particular index
    l1.set(1,10);
    System.out.println(l1);

    //removing element of index i
    l1.remove(3);
    System.out.println(l1);

    //removing an element without knowing its index
    System.out.println(l1.remove(Integer.valueOf(43)));
    System.out.println(l1);

    //checking that if element exist in Arraylist 
    boolean ans = l1.contains(Integer.valueOf(2));
    System.out.println(ans);

    //If you dont specify class type you can put there anything
    ArrayList l2 = new ArrayList<>();
    l2.add(32.2f);
    l2.add(30);
    l2.add("Hello this is nirmal");
    System.out.println(l2);
    }
}
