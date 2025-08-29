import java.util.ArrayList;

public class lec37c {
    static ArrayList<Integer> allIndices(int[] a, int n, int target, int idx) {
        ArrayList<Integer> ans = new ArrayList<>();
        // base case
        if (idx >= n) {
            return ans; // return empty arraylist
        }


        // self work
        if (a[idx] == target) {
            ans.add(idx);
        }
        // recursive work
        ArrayList<Integer> smallAns = allIndices(a, n, target, idx + 1);

        ans.addAll(smallAns);
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 5, 9, 3, 4, 5, 5 };
        int target = 5;
        int n = arr.length;
        ArrayList<Integer> ans = allIndices(arr, n, target, 0);
        for (Integer i : ans) {
            System.out.println(i);
        }

    }
}
