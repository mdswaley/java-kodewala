package collection_framework.Map.HashMap;

import java.util.HashMap;
import java.util.Map;

public class RemoveKey {
    public static void main(String[] args) {
        Map<String, String> map = new HashMap<>();

        map.put("101", "Rohit");
        map.put("102", "Bob");
        map.put("103", "Alice");

        System.out.println(map.remove("101")); // return value

        System.out.println(map.remove("102", "Bab")); // return boolean
    }
}
