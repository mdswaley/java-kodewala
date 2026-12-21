package collection_framework.FailSafe;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapEx {
    public static void main(String[] args) {
//        It is Weakly consistent :- Weakly Consistent Iterator means an iterator can continue
//                                   traversing a collection even when other operations modify that collection.
//                                   It does not throw ConcurrentModificationException.
//        Does not allow null key and null value
//        Thread safe
        ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();


        map.put("MD", 23);
        map.put("Swaley", 22);
        map.put("Raaj", 24);
        map.put("Hardik", 30);

        Set<Map.Entry<String, Integer>> set = map.entrySet();

        System.out.println(set);

        Iterator<Map.Entry<String, Integer>> itr = set.iterator();

        while (itr.hasNext()){
            Map.Entry<String, Integer> getting = itr.next();

            map.remove("MD");

            System.out.println(getting);
        }

        System.out.println(map);



    }
}
