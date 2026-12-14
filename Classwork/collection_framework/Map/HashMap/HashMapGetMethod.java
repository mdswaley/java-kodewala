package collection_framework.Map.HashMap;

import java.util.HashMap;
import java.util.Map;

public class HashMapGetMethod {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();

        map.put("MD", 23);
        map.put("Swaley", 24);
        map.put("Raaj", 31);
        map.put("Rohit", 19);
        map.put("Bob", 40);

        System.out.println(map.get("Raaj")); // op:- 31
    }
}

// Q) how get() work internally

// 1. find the hashCode for key provided in get(). i.e :- map.get("Raaj");
// 2. find bucket index for key
// 3. Check the nodes present at that bucket index.
//          Compare hash values and use equals() to identify the matching key.
// 4. If the key matches, return its corresponding value.
// 5. If no matching key is found, return null.
