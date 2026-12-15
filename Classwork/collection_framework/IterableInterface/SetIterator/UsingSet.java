package collection_framework.IterableInterface.SetIterator;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class UsingSet {
    public static void main(String[] args) {
        Set<String> products = new HashSet<>();

        products.add("TShirt");
        products.add("Pents");
        products.add("Shirt");
        products.add("Inner");

        Iterator<String> itr = products.iterator(); // Iterator is not working on a separate copy of the Set.
        // It is traversing the original Set.

        while (itr.hasNext()){
            String getting = itr.next();
            System.out.println(getting);
        }

    }
}
// hasNext() checks availability, while next() retrieves the next element.
