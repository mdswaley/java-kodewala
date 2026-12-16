package collection_framework.FailSafe;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class CopyOnWriteArrayListEx {
    public static void main(String[] args) {
        CopyOnWriteArrayList<String> arr = new CopyOnWriteArrayList<>();

        arr.add("Dooms");
        arr.add("Thor");
        arr.add("Peter");
        arr.add("Tony");

        Iterator<String> itr = arr.iterator();

        while (itr.hasNext()) {
            String ele = itr.next();

            arr.remove("Peter");

            System.out.println(ele);
        }

        System.out.println(arr);
    }
}

// fail-safe :- Iterator is an iterator that allows you to modify a collection
//              (add, remove, or update elements) while iterating over it without throwing a
//              ConcurrentModificationException.

// CopyOnWriteArrayList :-  creates a snapshot of the array when the iterator is created.


