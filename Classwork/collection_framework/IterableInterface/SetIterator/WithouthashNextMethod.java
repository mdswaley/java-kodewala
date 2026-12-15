package collection_framework.IterableInterface.SetIterator;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class WithouthashNextMethod {
    public static void main(String[] args) {
        Set<String> set = new HashSet<>();

        set.add("Java");
        set.add("Python");

        Iterator<String> itr = set.iterator();

        System.out.println(itr.next()); // print first element only (Java)
        System.out.println(set.iterator().next()); // other way
    }
}
