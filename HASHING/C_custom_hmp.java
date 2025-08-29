package HASHING;

import java.util.LinkedList;

public class C_custom_hmp {
  static class MyHashMap<K,V>{
      public static final int Default_capacity = 16;
      public static final float Default_load_factor = 0.75f;

      private class Node {
        K key;
        V value;
        
        Node(K key , V value){
          this.key = key;
          this.value = value;
        }
      }
      
      private int n;
      private LinkedList<Node>[] buckets;
      
      private void initBuckets(int N){
        buckets = new LinkedList[N];
        for(int i=0; i<buckets.length; i++){
          buckets[i] = new LinkedList<>();
        }
      }

      public MyHashMap(){
        initBuckets(Default_capacity);
      }

      public int size(){
        return n;
      }

      private void rehash(){
        LinkedList<Node>[] oldBuckets = buckets;
        initBuckets(oldBuckets.length * 2);
        n = 0;
        
        for (var bucket : oldBuckets) {
          for (var node : bucket) {
            put(node.key, node.value);
          }
        }
      }

      private int hashFunction(K key){
        int hc = key.hashCode();
        return Math.abs(hc) % buckets.length;
      }

      private int searchInBucket(LinkedList<Node> ll, K key){
        for (int i = 0; i < ll.size(); i++) {
            if (ll.get(i).key.equals(key)) { // Fix condition
                return i;
            }
        }
        return -1;
      }

      public void put(K key , V value){
        int bi = hashFunction(key);
        LinkedList<Node> currBucket = buckets[bi];
        int ei = searchInBucket(currBucket, key); 
        
        if (ei == -1) {
          Node node = new Node(key, value);
          currBucket.add(node);
          n++;
        } else {
          Node currNode = currBucket.get(ei);
          currNode.value = value;
        }
        
        if (n >= buckets.length * Default_load_factor) {
          rehash();
        }
      }

      public V get(K key){
        int bi = hashFunction(key);
        LinkedList<Node> currBucket = buckets[bi];
        int ei = searchInBucket(currBucket, key);
        
        if (ei != -1) {
          return currBucket.get(ei).value;
        }
        return null;
      }

      public V remove(K key){
        int bi = hashFunction(key);
        LinkedList<Node> currBucket = buckets[bi];
        int ei = searchInBucket(currBucket, key);
        
        if (ei != -1) {
          Node currNode = currBucket.get(ei);
          V val = currNode.value;
          currBucket.remove(ei);
          n--; // Fix: decrement size
          return val;
        }
        return null;
      }
  } 

  public static void main(String[] args) {
    MyHashMap<String, Integer> mp = new MyHashMap<>();
    mp.put("India", 100);
    mp.put("USA", 200);
    mp.put("UK", 300);
    
    System.out.println(mp.get("India"));  // Output: 100
    System.out.println(mp.size());        // Output: 3
    System.out.println(mp.get("Idia"));   // Output: null
    System.out.println(mp.size());        // Output: 3

    System.out.println(mp.remove("India")); // Output: 100
    System.out.println(mp.remove("India")); // Output: null
    System.out.println(mp.size());          // Output: 2
  }
}
