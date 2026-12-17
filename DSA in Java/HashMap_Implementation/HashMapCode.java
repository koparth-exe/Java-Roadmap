/*
================================================================================
  HASHMAP IMPLEMENTATION IN JAVA — COMPLETE VIDEO NOTES (Apna College)
================================================================================

1. WHAT IS A HASHMAP?
   - A HashMap stores data in Key-Value pairs (e.g., "India" -> 190).
   - Keys are ALWAYS unique; values can be duplicate.
   - Internally, it is an unordered data structure (insertion order is not preserved).
   - All core operations — put(), get(), containsKey(), remove() — run in
     O(1) average time complexity.

2. INTERNAL IMPLEMENTATION (HOW HASHMAP WORKS UNDER THE HOOD)
   - In Java (pre-Java 8 conceptual model taught in this video), a HashMap is
     implemented as an **Array of LinkedLists**.
   - Each index in the array is called a **Bucket** (bucket index = `bi`).
   - Each element inside a bucket's LinkedList is a **Node** storing `(key, value)`.
   - Let:
       * `n` = total number of Nodes (key-value pairs) stored across all buckets.
       * `N` = total number of Buckets (size of the array, `buckets.length`).

3. HASHING & HASH FUNCTION
   - Hashing converts a key of any type (String, Integer, etc.) into a fixed
     integer array index (bucket index `bi`).
   - A hash function acts like a black box: same key ALWAYS returns the exact
     same bucket index `bi`.
   - In Java, every object has `.hashCode()`, which returns an integer (can be
     positive or negative).
   - To map it safely into `[0, N - 1]`:
         bi = Math.abs(key.hashCode()) % N;

4. HOW `put(K key, V value)` WORKS
   Step 1: Pass `key` to `hashFunction(key)` -> get bucket index `bi`.
   Step 2: Search the LinkedList at `buckets[bi]` using `searchInLL(key, bi)`
           -> get data index `di`.
   Step 3: Two cases:
           - If `di == -1` (Key does NOT exist):
             Add a `new Node(key, value)` to `buckets[bi]` and increment `n++`.
           - If `di != -1` (Key ALREADY exists):
             Update the existing node's value: `node.value = value`.
   Step 4: Check the Load Factor (`lambda = (double) n / N`).
           If `lambda > K` (threshold `K = 2.0`), call `rehash()`.

5. LOAD FACTOR (lambda) & REHASHING
   - Average nodes per bucket: `lambda = n / N`.
   - Time complexity of `put()`, `get()`, `remove()`, `containsKey()` is O(lambda).
   - To guarantee O(1) time complexity, `lambda` must stay <= a constant threshold `K`
     (here `K = 2.0`; in Java's actual `java.util.HashMap`, default load factor is `0.75`).
   - When `lambda > K`, **Rehashing** is triggered:
       1. Save the current `buckets` array into `oldBucket`.
       2. Create a new `buckets` array of double size (`N * 2`) with empty LinkedLists.
       3. Loop over every node in `oldBucket` and re-insert it into the new `buckets`
          using `put(node.key, node.value)`.
   - Re-inserting spreads nodes across more buckets, reducing `lambda` and restoring O(1).

6. TIME COMPLEXITY SUMMARY
   - Average Case (put, get, containsKey, remove): O(lambda) = O(1)
   - Worst Case (all keys collide into the same bucket, or during rehashing): O(n)
   - Note: Since Java 8, if a single bucket's LinkedList grows past a threshold (8 nodes),
     Java's built-in HashMap converts that bucket into a Red-Black Tree for O(log n) worst case.

7. IMPORTANT BUG NOTES FROM THIS LECTURE CODE
   - The code below is the EXACT code written in the video.
   - Watch out for two subtle bugs if you scale this code for real/interview use:
       (a) In `rehash()`, `N` should be updated (`N = N * 2;`) and `n` reset (`n = 0;`)
           before re-inserting, otherwise `put()` increments `n` twice and `hashFunction`
           still mods by the old `N`, risking an infinite loop.
       (b) In `searchInLL()`, `ll.get(i).key == key` compares object references rather
           than content; in Java, `ll.get(i).key.equals(key)` is safer for Strings/Objects.
================================================================================
*/

// Imports all utility classes from java.util (specifically LinkedList and ArrayList used here)
import java.util.*;

// Outer public class matching the file name HashMapCode.java
public class HashMapCode {

    // Static inner class implementing a custom generic HashMap;
    // <K, V> are Java Generics allowing keys (K) and values (V) of any reference type (e.g., String, Integer)
    static class HashMap<K,V> { //generics

        // Private inner Node class representing one key-value pair stored inside a bucket's LinkedList
        private class Node {
            // Stores the key of generic type K
            K key;
            // Stores the value of generic type V
            V value;

            // Constructor to initialize a Node with a given key and value
            public Node(K key, V value) {
                // Assigns the passed key parameter to this Node's key field
                this.key = key;
                // Assigns the passed value parameter to this Node's value field
                this.value = value;
            }
        }

        // n tracks the total number of Nodes (key-value pairs) currently in the HashMap
        private int n; //n - nodes
        // N tracks the total number of Buckets (size of the buckets array)
        private int N; //N - buckets
        // Array of LinkedLists where each index is a bucket holding a LinkedList of Node objects
        private LinkedList<Node> buckets[]; //N = buckets.length

        // Suppresses Java's compiler warning for creating a generic array (new LinkedList[4])
        @SuppressWarnings("unchecked")
        // Constructor for HashMap: initializes the bucket array with default capacity 4
        public HashMap() {
            // Sets initial bucket count N to 4
            this.N = 4;
            // Allocates an array of 4 LinkedList references (initially all elements are null)
            this.buckets = new LinkedList[4];
            // Loops through every index from 0 to 3 to initialize each bucket
            for(int i=0; i<4; i++) {
                // Creates an empty LinkedList at bucket index i so we can safely add Nodes later
                this.buckets[i] = new LinkedList<>();
            }
        }

        // Hash function: converts any key into a valid bucket index in the range [0, N - 1]
        private int hashFunction(K key) {
            // Calls Java's built-in hashCode() method to get an integer hash value (can be negative or positive)
            int bi = key.hashCode();
            // Takes absolute value to make it non-negative, then applies modulo N to fit within array bounds [0, N-1]
            return Math.abs(bi) % N;
        }

        // Searches for a specific key inside the LinkedList at bucket index 'bi'
        // Returns its data index (di) if found, or -1 if the key does not exist
        private int searchInLL(K key, int bi) {
            // Retrieves the LinkedList located at bucket index 'bi'
            LinkedList<Node> ll = buckets[bi];

            // Iterates through every Node in that bucket's LinkedList
            for(int i=0; i<ll.size(); i++) {
                // Checks if the current Node's key matches the target key
                // (Interview tip: use ll.get(i).key.equals(key) in production for Strings/Objects)
                if(ll.get(i).key == key) {
                    // Key found! Return its index 'i' inside this LinkedList (data index = di)
                    return i; //di
                }
            }

            // Key was not found in the entire LinkedList; return -1 as a sentinel value
            return -1;
        }

        // Suppresses unchecked generic array creation warning for new LinkedList[N*2]
        @SuppressWarnings("unchecked")
        // Doubles the bucket array size and redistributes all existing Nodes to keep lambda low (O(1) performance)
        private void rehash() {
            // Saves a reference to the current (old) buckets array so we don't lose existing data
            LinkedList<Node> oldBucket[] = buckets;
            // Replaces 'buckets' with a brand-new array of double capacity (N * 2)
            // (Bug note: in production, also update N = N * 2; and reset n = 0; right here)
            buckets = new LinkedList[N*2];

            // Loops through every slot in the newly sized buckets array
            for(int i=0; i<N*2; i++) {
                // Initializes each new bucket with an empty LinkedList
                buckets[i] = new LinkedList<>();
            }

            // Loops over every bucket in the oldBucket array
            for(int i=0; i<oldBucket.length; i++) {
                // Gets the LinkedList stored at index i of the old bucket array
                LinkedList<Node> ll = oldBucket[i];
                // Loops through every Node inside that old LinkedList
                for(int j=0; j<ll.size(); j++) {
                    // Fetches the j-th Node from the old LinkedList
                    Node node = ll.get(j);
                    // Re-inserts the Node's key and value into the new larger buckets array using put()
                    put(node.key, node.value);
                }
            }
        }

        // Inserts a new key-value pair into the HashMap, or updates the value if the key already exists
        public void put(K key, V value) {
            // Computes the bucket index (bi) for the given key using the hash function
            int bi = hashFunction(key);
            // Searches the bucket's LinkedList for the key to get its data index (di); returns -1 if absent
            int di = searchInLL(key, bi); //di = -1

            // Case 1: Key does not exist in the HashMap yet
            if(di == -1) { //key doesn't exist
                // Creates a new Node(key, value) and appends it to the LinkedList at buckets[bi]
                buckets[bi].add(new Node(key, value));
                // Increments total node count 'n' by 1
                n++;
                // Case 2: Key already exists at data index 'di' inside buckets[bi]
            } else { //key exists
                // Fetches the existing Node at position 'di'
                Node node = buckets[bi].get(di);
                // Overwrites its old value with the new value (no duplicate key created)
                node.value = value;
            }

            // Calculates the current load factor lambda = (total nodes / total buckets) as a decimal
            double lambda = (double)n/N;
            // Checks if load factor exceeds the threshold K = 2.0
            if(lambda > 2.0) {
                // Triggers rehashing to double bucket capacity and keep operations O(1)
                rehash();
            }
        }

        // Checks whether a given key exists in the HashMap; returns true if present, false otherwise
        public boolean containsKey(K key) {
            // Finds which bucket the key belongs to
            int bi = hashFunction(key);
            // Searches that bucket's LinkedList for the key
            int di = searchInLL(key, bi); //di = -1

            // If data index is -1, key is not present in the map
            if(di == -1) { //key doesn't exist
                // Returns false
                return false;
                // Otherwise, key exists at index 'di'
            } else { //key exists
                // Returns true
                return true;
            }
        }

        // Removes the entry for the specified key and returns its value (or null if key doesn't exist)
        public V remove(K key) {
            // Finds the bucket index for the key
            int bi = hashFunction(key);
            // Searches that bucket's LinkedList for the key's data index
            int di = searchInLL(key, bi); //di = -1

            // If key does not exist in the HashMap
            if(di == -1) { //key doesn't exist
                // Nothing to remove; return null
                return null;
                // If key exists at position 'di'
            } else { //key exists
                // Removes the Node at index 'di' from buckets[bi] and stores the removed Node
                Node node = buckets[bi].remove(di);
                // Decrements total node count 'n' by 1
                n--;
                // Returns the value stored in the removed Node
                return node.value;
            }
        }

        // Retrieves and returns the value associated with the given key (or null if key doesn't exist)
        public V get(K key) {
            // Finds the bucket index for the key
            int bi = hashFunction(key);
            // Searches that bucket's LinkedList for the key's data index
            int di = searchInLL(key, bi); //di = -1

            // If key does not exist in the HashMap
            if(di == -1) { //key doesn't exist
                // Return null to indicate the key is absent
                return null;
                // If key exists at position 'di'
            } else { //key exists
                // Retrieves the Node at index 'di' from buckets[bi]
                Node node = buckets[bi].get(di);
                // Returns the value stored inside that Node
                return node.value;
            }
        }

        // Returns an ArrayList containing all keys currently stored in the HashMap
        public ArrayList<K> keySet() {
            // Creates an empty ArrayList to collect all keys
            ArrayList<K> keys = new ArrayList<>();

            // Outer loop: iterates over every bucket index (bi) in the buckets array
            for(int i=0; i<buckets.length; i++) { //bi
                // Gets the LinkedList at bucket index i
                LinkedList<Node> ll = buckets[i];
                // Inner loop: iterates over every Node (data index di) inside that LinkedList
                for(int j=0; j<ll.size(); j++) { //di
                    // Fetches the j-th Node
                    Node node = ll.get(j);
                    // Adds that Node's key to the keys ArrayList
                    keys.add(node.key);
                }
            }
            // Returns the complete list of keys
            return keys;
        }

        // Checks whether the HashMap has zero key-value pairs
        public boolean isEmpty() {
            // Returns true if total node count n is 0, false otherwise
            return n == 0;
        }
    }

    // Main method to test our custom HashMap implementation
    public static void main(String args[]) {
        // Instantiates our custom HashMap with String keys and Integer values
        HashMap<String, Integer> map = new HashMap<>();
        // Inserts key "India" with value 190
        map.put("India", 190);
        // Inserts key "China" with value 200
        map.put("China", 200);
        // Inserts key "US" with value 50
        map.put("US", 50);

        // Retrieves all keys stored in the HashMap into an ArrayList
        ArrayList<String> keys = map.keySet();
        // Loops through each key in the ArrayList
        for(int i=0; i<keys.size(); i++) {
            // Prints each key followed by a space and its corresponding value fetched via map.get()
            System.out.println(keys.get(i)+" "+map.get(keys.get(i)));
        }

        // Removes the entry with key "India" from the HashMap
        map.remove("India");
        // Attempts to get "India" after removal -> prints null
        System.out.println(map.get("India"));
    }
}