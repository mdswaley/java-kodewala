package collection_framework.set;

import java.util.HashSet;

public class IntegerHashSet {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();

        set.add(10);
        set.add(20);
        set.add(10);
        set.add(30);

        System.out.println(set.contains(20)); // true
        System.out.println(set.remove(10)); // true
        System.out.println(set); // [20, 30]
    }
}
