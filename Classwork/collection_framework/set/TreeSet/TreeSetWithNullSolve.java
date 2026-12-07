package collection_framework.set.TreeSet;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

// One additional detail: A TreeSet using a custom Comparator can support null
// if that comparator explicitly handles null values.

public class TreeSetWithNullSolve {
    public static void main(String[] args) {
//        when you want to add null first
        Set<Integer> set1 = new TreeSet<>(
                Comparator.nullsFirst(Comparator.naturalOrder())
        );

//        when you want to add null last
        Set<Integer> set = new TreeSet<>(
                Comparator.nullsLast(Comparator.naturalOrder())
        );

        set.add(42);
        set.add(21);
        set.add(45);
        set.add(null);
        set.add(32);

        System.out.println(set);
    }
}
// It combines two comparators:
//- Comparator.nullsFirst() → Places null before all non-null elements.
//- Comparator.naturalOrder() → Sorts non-null elements in ascending order.