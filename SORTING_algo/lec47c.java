package SORTING_algo;
import java.util.ArrayList;
import java.util.Collections;

public class lec47c {
// Here we use arry of arraylist
    static void bucketSort(float[] arr){
        int n=arr.length;
        //Buckets
     ArrayList<Float>[] buckets = new ArrayList[n];
     //Create empty buckets
     for(int i=0;i<n;i++){
        buckets[i]=new ArrayList<Float>();
     }
     //Add elements into our buckets
     for(int i=0;i<n;i++){
        int bucketindex = (int) (arr[i] * n);
        buckets[bucketindex].add(arr[i]);
     }
    //Sort each bucket individually
    for(int i=0;i<buckets.length;i++){
        Collections.sort(buckets[i]);
    }
    //Merge all buckets to get final sorted array
    int index=0;
    for(int i=0;i<buckets.length;i++){
        ArrayList<Float> currBucket = buckets[i];
        for(int j=0;j<currBucket.size();j++){
            arr[index++]=currBucket.get(j);

        }
    }
    }
    public static void main(String[] args) {
    float [] arr ={0.5f,0.4f,0.7f,0.12f,0.1f};
    bucketSort(arr);
    for(float val : arr){
        System.out.print(val + " ");
    }
    }
}
