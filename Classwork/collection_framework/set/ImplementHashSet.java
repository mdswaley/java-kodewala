package collection_framework.set;

import java.util.HashSet;

// unorder set
// only unique elements
// use hashing to store elements
// REMEMBER :- internally set uses HashMap
public class ImplementHashSet {
//    how the capacity increase ? --> double the capacity
//    we already have formula to find index like till java 7. then why they introduce spreadHash formula ? --> reduce hash collisions
    public static void main(String[] args) {

        String element = "Chennai";
        int hash = element.hashCode();
        System.out.println(hash);

//        till java 7 use this formula (in this case there is a chance of hash collision
//        bitwise AND operator = hash & (N-1) --> -1887669656 & 15 --> 0 to 15 (res) --> 4th index

//       so to avoid collision after java 7
        int spreadHash = hash ^ (hash >>> 16);
        int index = spreadHash & 15;
        System.out.println(index);

//        Default capacity is 16 (0 to 15). Here the capacity will double after adding 17th element like 32 new capacity
        HashSet<String> set = new HashSet<>();

        set.add("BLR");
        set.add("DL");
        set.add("CH");
        set.add("BLR");
        set.add("AHM");
        set.add(null); // always go in 0th index

        System.out.println(set);
    }
}
