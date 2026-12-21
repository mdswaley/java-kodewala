package collection_framework.FailSafe;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class CopyOnWriteArrayListEx {
    public static void main(String[] args) {
//        Thread safe
        CopyOnWriteArrayList<String> arr = new CopyOnWriteArrayList<>();

        arr.add("Dooms");
        arr.add("Thor");
        arr.add("Peter");
        arr.add("Tony");

//        Iterator takes a snapshot of array (arr).
        Iterator<String> itr = arr.iterator(); // iterator captures the reference to the original array (arr.iterator())

        while (itr.hasNext()) { // reading from snapshot of arr (original)
            String ele = itr.next(); // return "Dooms"; return Thor; return Peter

            arr.remove("Peter"); // arr = ["Dooms", "Thor", "Tony"]; updated array

            System.out.println(ele); // print Dooms; print Thor; print Peter; print Tony (here,
            // terator is reading from the original snapshot, so it print "Peter" even we remove from arr.
            // it is bcz Iterator not work in updated array
        }

        System.out.println(arr);
    }
}

// fail-safe :- Iterator that allows you to modify a collection
//              (add, remove, or update elements) while iterating over it without throwing a
//              ConcurrentModificationException.

// CopyOnWriteArrayList :-  creates a snapshot of the array when the iterator is created.


