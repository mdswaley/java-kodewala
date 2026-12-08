package collection_framework.set.TreeSet;

import java.util.*;

public class ReverseOrder {
    public static void main(String[] args) {
//        Option 1: using compareTo()
//        Set<Integer> set = new TreeSet<>((a , b) -> b.compareTo(a));

//        Option 2: using Collections.reverseOrder()
        Set<Integer> set = new TreeSet<>(Collections.reverseOrder()); // reverseOrder() return Comparator. so for that it maintain uniqueness

        set.add(10);
        set.add(40);
        set.add(20);
        set.add(30);
        set.add(50);
        set.add(50);

        System.out.println(set);
    }
}
