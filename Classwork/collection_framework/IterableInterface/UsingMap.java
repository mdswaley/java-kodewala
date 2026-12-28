package collection_framework.IterableInterface;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class UsingMap {
    public static void main(String[] args) {
        Map<String, String> map = new HashMap<>();

        map.put("Raaj", "IT");
        map.put("Alice", "Civil");
        map.put("Bob", "Mech");
        map.put("Danish", "Agriculture");

//        Map cannot directly iterate. BCZ it is not part of collection and Iterable interface
//        So we need to convert to set using entrySet(). it will give Set<Map.Entry<K, V>>
//        Convert the map to set of Entries(Map --> Set --> apply Iterator)
        Set<Map.Entry<String, String>> set =  map.entrySet();

//        convert map to Set
        System.out.println(set);

//        Then we can use iterator
        Iterator<Map.Entry<String, String>> itr = set.iterator();
        while (itr.hasNext()){
            Map.Entry<String, String> getting = itr.next();

            System.out.println(getting.getKey()+" : "+getting.getValue());
        }
    }
}
