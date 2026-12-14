package collection_framework.Map.HashMap;

import java.util.HashMap;
import java.util.Map;

public class HashMapWithNull {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();

//        In map only one null key allowed
//        If you add another null key. It will override the previous null key if value changed.
        map.put(null, 10);
        map.put(null, 20);
        map.put("MS", null);
        map.put("Dhoni", null);

        System.out.println(map.size());
        System.out.println(map.get(null)); // getting updated value
    }
}
