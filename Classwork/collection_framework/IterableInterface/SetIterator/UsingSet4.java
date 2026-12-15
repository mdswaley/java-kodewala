package collection_framework.IterableInterface.SetIterator;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class UsingSet4 {
    public static void main(String[] args) {
        Set<String> set = new HashSet<>();

        set.add("Java");
        set.add("Python");
        set.add("Spring");

        System.out.println(set);
//        prints :- [Java, Spring, Python]

        Iterator<String> itr = set.iterator();

        while (itr.hasNext()){
            String val = itr.next();

            if (val.equals("Spring")){
                System.out.println(val);
                itr.remove(); // works on original set. So removing from itr cause to remove from set as well.
            }
        }

        System.out.println(set); // prints :- [Java, Python]
    }
}
