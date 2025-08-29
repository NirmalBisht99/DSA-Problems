//  making my own ArrayList

import java.util.Arrays;

public class f_arrayList {
    public static class Arraylist{
    int [] arr = new int[5];
        int idx = 0;
        int size = 0;
        public void add(int ele){
            if(size==arr.length){
                int[] brr =Arrays.copyOf(arr, arr.length*2);
                    // arr=new int[brr.length];
                    // arr=Arrays.copyOf(brr, brr.length);
                    arr=brr;

            }
            arr[idx]=ele;
            idx++;
            size++;
        }
        public int size(){
            return size;
        }
}
    public static void main(String[] args) {
        Arraylist arr = new Arraylist();
        arr.add(1);
        arr.add(2);
        arr.add(3);
        arr.add(4);
        arr.add(5);
        System.out.println(arr.size);
        arr.add(6);
        System.out.println(arr.size);

    }

}