package collection_framework.set.LinkedHashSet;

import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSet1 {
    public static void main(String[] args) {
        Set<String> set = new LinkedHashSet<>();

        set.add("BLR");
        set.add("Delhi");
        set.add("GGN");
        set.add("AHM");
        set.add("HYD");
        set.add("CH");
        set.add("BLR");
        set.add("CH");
        set.add(null); // we can add null

        System.out.println(set);
    }
}

// LinkedHashSet1 :- its functionality is similar to the HashSet (like Hashing, Re-Hashing, capacity,
// loadFactor/Threshold, equals/hashCode, Treeify, UnTreeify)

// Difference is ->
//  1. Maintain insertion order. HashSet doesn't
//  2. Internally uses LinkedHashMap.
//  3. Maintains a doubly linked list. while storing the elements

// Important: Both (HashSet and LinkedHashSet) have O(1) average time complexity for insertion, deletion and searching.
// However, LinkedHashSet requires extra memory for maintaining insertion order.