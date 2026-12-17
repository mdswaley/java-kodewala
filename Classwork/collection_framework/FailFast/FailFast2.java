package collection_framework.FailFast;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class FailFast2 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();

        list.add("Dooms");
        list.add("Thor");
        list.add("Loki");

        Iterator<String> itr = list.iterator();

        while (itr.hasNext()){
            String element = itr.next();

             itr.remove(); // remove last element returned by itr.next() from the original collection.

            System.out.println(element);
        }

        System.out.println(list);
    }
}

// Q) When we remove from Iterator but actually my array list got empty Why ?
// A-> bcz Here Iterator works in the original List.
//      So when we remove from itr indirectly we remove from list
