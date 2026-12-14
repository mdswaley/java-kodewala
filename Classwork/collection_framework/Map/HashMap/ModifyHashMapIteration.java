package collection_framework.Map.HashMap;

import java.util.HashMap;
import java.util.Map;

public class ModifyHashMapIteration {
    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap<>();

        map.put(1, "Java");
        map.put(2, "Python");
        map.put(3, "JS");

        for (Integer i : map.keySet()){
            if(i == 2) map.remove(2);
        }

        System.out.println(map);
    }
}
