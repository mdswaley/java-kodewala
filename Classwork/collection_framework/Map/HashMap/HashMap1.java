package collection_framework.Map.HashMap;

import java.util.*;

public class HashMap1 {
    public static void main(String[] args) {
        Set<String> set = new HashSet<>(); // internally use HashMap
        set.add("xyz"); // HashMap --> key = xyz, value ? --> dummy value
        System.out.println(set);

//      Storing key(key will be unique) and value (can be duplicate)
        Map<String, String> map = new HashMap<>(); // default capacity --> 16

        map.put("KA", "BLR");
        map.put("TN", "CH");
        map.put("TS", "HYD");
        map.put("AP", "VPT");
        map.put("GJ", "Gandhinagar1"); //  if key is same. then it will check for value if updated then update the result
        map.put("GJ", "Gandhinagar2"); // op :- GJ -> Gandhinagar2
        map.put("PB", "CG"); // value can be duplicate
        map.put("HR", "CG");
        map.put(null, "CG"); // only one null key is allowed
        map.put(null, "CG");
        map.put("OD", null); // can add multiple null values
        map.put("CSD", null);
        map.put("Avxs", null);


        System.out.println(map);
    }
}
