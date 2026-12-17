# HashMap Implementation in Java — Complete Notes

**Lecture:** HashMap Implementation in Java | Java with DSA (Apna College)

---

## 1. What Is a HashMap?

A **HashMap** is a key-value data structure that provides **O(1) average time complexity** for insertion, lookup, and deletion.

- **Keys** are always unique. Inserting an existing key overwrites its previous value.
- **Values** can be duplicated.
- **Unordered:** Elements are not stored in insertion order or sorted order.

### Core Functions Implemented

| Function | Purpose | Avg. Time |
|---|---|---|
| `put(K, V)` | Insert or update a key-value pair | O(1) |
| `get(K)` | Return value for key (or `null`) | O(1) |
| `containsKey(K)` | Check if key exists (`true`/`false`) | O(1) |
| `remove(K)` | Delete key and return its value | O(1) |
| `keySet()` | Return all keys in an `ArrayList<K>` | O(n + N) |
| `isEmpty()` | Check if map has zero nodes | O(1) |

---

## 2. Internal Architecture: Array of LinkedLists

Internally, a HashMap is built using an **Array of LinkedLists**:

```text
buckets[] (Array of size N)
Index 0 (bi=0) -> [ ("China", 200) ] -> null
Index 1 (bi=1) -> null (empty LinkedList)
Index 2 (bi=2) -> [ ("India", 190) ] -> [ ("US", 50) ] -> null
Index 3 (bi=3) -> null (empty LinkedList)
```

### Key Terminology

- **Bucket:** Each slot in the array (`buckets[bi]`).
- **`bi` (Bucket Index):** The array index returned by the hash function (`0` to `N - 1`).
- **`di` (Data Index):** The index of a specific `Node` inside the LinkedList at `buckets[bi]`.
- **`n`:** Total number of nodes (key-value pairs) stored in the HashMap.
- **`N`:** Total number of buckets (`buckets.length`).
- **Collision:** When two different keys produce the same bucket index `bi` and get chained in the same LinkedList (e.g., `"India"` and `"US"` both at `bi = 2`).

---

## 3. Hashing & The Hash Function

**Hashing** is the process of transforming a key into a fixed integer index.

```java
private int hashFunction(K key) {
    int bi = key.hashCode();
    return Math.abs(bi) % N;
}
```

1. **`key.hashCode()`:** Built-in Java `Object` method that returns a deterministic integer hash for any key. It can be **positive or negative** and larger than `N`.
2. **`Math.abs(bi)`:** Converts negative hash codes into positive integers.
3. **`% N`:** Compresses the result into the valid array index range `[0, N - 1]`.

> **Key Property:** For the same key and same `N`, `hashFunction(key)` always returns the exact same `bi`.

---

## 4. Step-by-Step Workflow of `put(K key, V value)`

1. **Hash the key:** Compute `bi = hashFunction(key)`.
2. **Search the bucket:** Call `di = searchInLL(key, bi)` to scan `buckets[bi]`.
3. **Insert or Update:**
    - **If `di == -1` (Key doesn't exist):** Append `new Node(key, value)` to `buckets[bi]` and increment `n++`.
    - **If `di != -1` (Key exists):** Fetch `buckets[bi].get(di)` and update `node.value = value`.
4. **Check Load Factor:** Compute `lambda = (double) n / N`. If `lambda > 2.0`, call `rehash()`.

### How `get`, `containsKey`, and `remove` Reuse the Same Pattern

Every lookup operation runs the exact same first two steps:
1. `bi = hashFunction(key)`
2. `di = searchInLL(key, bi)`

Then:
- **`get(key)`:** If `di == -1` return `null`; else return `buckets[bi].get(di).value`.
- **`containsKey(key)`:** If `di == -1` return `false`; else return `true`.
- **`remove(key)`:** If `di == -1` return `null`; else remove node at `di`, decrement `n--`, and return its value.

---

## 5. Load Factor (λ) & Rehashing

### Why Rehashing Is Needed

- Searching a bucket takes time proportional to the length of its LinkedList.
- On average, each bucket holds `λ = n / N` nodes.
- Therefore, operations take **O(λ)** time.
- As `n` grows while `N` stays fixed, `λ` grows and performance degrades toward **O(n)**.

To guarantee **O(1)** average time, we enforce:

```text
λ = n / N <= K   (where K is a constant threshold, e.g., K = 2.0)
```

*(Java's built-in `java.util.HashMap` uses a default threshold of `0.75` and initial capacity `16`.)*

### Rehashing Steps (Triggered when `λ > K`)

1. Store the old array: `LinkedList<Node> oldBucket[] = buckets;`.
2. Allocate a new array of **double capacity**: `buckets = new LinkedList[N * 2];`.
3. Initialize every new slot with an empty `LinkedList<>()`.
4. Traverse every bucket and every node in `oldBucket`, calling `put(node.key, node.value)` to redistribute nodes across the larger array.

---

## 6. Time Complexity Analysis

| Case | Complexity | When It Happens |
|---|---|---|
| **Average Case** | **O(λ) ≈ O(1)** | Hash function distributes keys uniformly across buckets; `λ <= K`. |
| **Worst Case** | **O(n)** | All keys hash to the exact same bucket (extreme collisions), OR during a single `rehash()` call. |

### Java 8+ Optimization Note

In modern Java (Java 8 and later), `java.util.HashMap` starts each bucket as a LinkedList, but when a bucket exceeds **8 nodes** (and total table capacity is at least 64), it automatically converts that bucket into a **Balanced Binary Search Tree (Red-Black Tree)**, improving worst-case lookup from **O(n)** to **O(log n)**.

---

## 7. Known Edge Cases in the Video's Code (Interview Prep)

Keep these two points in mind when writing a custom HashMap in coding interviews:

1. **Updating `N` and `n` inside `rehash()`:**
    - In the lecture code, `N` is not updated to `N * 2` and `n` is not reset to `0` before re-calling `put()`.
    - Adding `N = N * 2;` and `n = 0;` right after creating the new `buckets` array ensures `hashFunction()` uses the doubled capacity and `n` does not double-count existing nodes (preventing infinite recursion during rehashing).
2. **Comparing Keys with `.equals()` instead of `==`:**
    - In `searchInLL()`, `ll.get(i).key == key` checks memory reference equality.
    - Using `ll.get(i).key.equals(key)` compares actual values, which is essential for `new String("India")` or custom object keys.