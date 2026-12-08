package collection_framework.set.TreeSet;

import java.util.Set;
import java.util.TreeSet;

public class ComparatorUsingLambdaExp {
    public static void main(String[] args) {
        Set<Integer> set = new TreeSet<>((a, b) -> 0);

        set.add(20);
        set.add(30);
        set.add(10);
        set.add(40);

        System.out.println(set); // only 20 will print. while comparing return 0. mean other elements are duplicate
        System.out.println(set.size()); // o/p : 1. bcz Comparator returns 0 for every comparison.
        // TreeSet considers all elements duplicate for sorting.
    }
}
