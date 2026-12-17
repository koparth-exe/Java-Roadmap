import java.util.*;

class HashMap1 {
    public static void main(String args[]) {
        // 1. Creation
        HashMap<String, Integer> map = new HashMap<>();

        // 2. Insertion
        map.put("India", 120);
        map.put("US", 30);
        map.put("China", 150);
        System.out.println(map);

        // Updating an existing key's value
        map.put("China", 180);
        System.out.println(map);

        // 3. Search / Lookup (containsKey)
        if (map.containsKey("Indonesia")) {
            System.out.println("key is present in the map");
        } else {
            System.out.println("key is not present in the map");
        }

        // Search / Lookup (get)
        System.out.println(map.get("China"));     // key exists -> prints 180
        System.out.println(map.get("Indonesia")); // key doesn't exist -> prints null

        // 4. Iteration (Method 1: using entrySet)
        for (Map.Entry<String, Integer> e : map.entrySet()) {
            System.out.println(e.getKey());
            System.out.println(e.getValue());
        }

        // Iteration (Method 2: using keySet)
        Set<String> keys = map.keySet();
        for (String key : keys) {
            System.out.println(key + " " + map.get(key));
        }

        // 5. Removal
        map.remove("China");
        System.out.println(map);
    }
}