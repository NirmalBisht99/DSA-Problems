package SORTING_algo;

public class lec44b {
    static void sortFruits(String[] arr) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            int min_idx = i;
            for (int j = i+1 ; j < n; j++) {
                if(arr[j].compareTo(arr[min_idx])<0){
                   min_idx = j; 
                }
            }
            if(min_idx != i){
              String temp = arr[min_idx];
              arr[min_idx] = arr[i];
              arr[i]=temp;
          }
     }
}

    public static void main(String[] args) {
        String[] arr = { "papaya", "lime", "watermelon", "apple", "mango", "kiwi" };
        sortFruits(arr);
        for (String val : arr)
            System.out.print(val + " ");
    }
}
