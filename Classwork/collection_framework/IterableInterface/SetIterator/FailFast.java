package collection_framework.IterableInterface.SetIterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class FailFast {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();

        list.add("Raaj");
        list.add("Dooms");
        list.add("Thor");
        list.add("Loki");

        Iterator<String> itr = list.iterator();

        while (itr.hasNext()){
            String element = itr.next();

            list.remove(2); // Fail-fast

            System.out.println(element);
        }
    }
}

// Fail-fast :- in collection when we add/remove some elements while iterating(structural changes).
//              it will throw exception (ConcurrentModificationException)

// how it happens :- it maintain modCount and expectedModCount
//                    when we add element initial modCount = 4 and itr expectedModCount = 4
//                    Then at the time of iterating we remove from list so modCount become = 5 and expectedModCount still = 4
//                    modCount != expectedModCount (Exception)
