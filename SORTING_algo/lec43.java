package SORTING_algo;

public class lec43 {
    static void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) { // first index is supposed to be already sorted
            int j = i; // begin of unsorted area
            while (j > 0 && arr[j] < arr[j - 1]) {
                int temp = arr[j];
                arr[j] = arr[j - 1];
                arr[j - 1] = temp;

                j--;
            }

        }
    }
    public static void main(String[] args) {
        int[] arr = { 7, 5, 3, 1, 4 };
        insertionSort(arr);
        for (int i = 0; i < arr.length; i++)
            System.out.println(arr[i] + "");
    }
}
