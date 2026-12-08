package collection_framework.set.TreeSet;

import java.util.Set;
import java.util.TreeSet;

public class RemoveFromTreeSet {
    public static void main(String[] args) {
        Set<Integer> set = new TreeSet<>();

        set.add(10);
        set.add(30);
        set.add(20);
        set.add(40);

        set.remove(20);

        System.out.println(set);
    }
}

// O/P :- [10, 30, 40]
