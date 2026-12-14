package collection_framework.Map.HashMap;

import java.util.HashMap;
import java.util.Map;

public class ModifyHashMapIteration {
    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap<>();

        map.put(1, "Java");
        map.put(2, "Python");
        map.put(3, "JS");

//      while Iterating. if you get structural modification
//      Then it will throw ConcurrentModificationException
        for (Integer i : map.keySet()){
            if(i == 2) map.remove(2);
        }

        System.out.println(map);
    }
}

// When iterator is created
//modCount --> 3 in HashMap

//expectedModCount --> 3 in Iterator

//Both values match
//The iterator can continue normally.

// After adding a new entry using map.put()
//  modCount --> 4 in HashMap

//  expectedModCount --> 3 in Iterator
// Values don't match!
//  The iterator detects the modification and throws ConcurrentModificationException when its check runs.
