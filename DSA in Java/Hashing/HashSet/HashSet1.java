import java.util.Iterator;

class HashSet1 {
    public static void main(String args[]) {
// Creation
        java.util.HashSet<Integer> set = new java.util.HashSet<>();

        // Insert
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(1); // Duplicate ignored

        // Size
        System.out.println("Size of set is : " + set.size());

        // Print all elements
        System.out.println(set);

        // Search - contains
        if (set.contains(1)) {
            System.out.println("set contains 1");
        }
        if (!set.contains(6)) {
            System.out.println("does not contain");
        }

        // Delete - remove
        set.remove(1);
        if (!set.contains(1)) {
            System.out.println("does not contain 1 - we deleted 1");
        }

        // Iterator
        Iterator it = set.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}