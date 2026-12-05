package collection_framework.set;

import java.util.HashSet;

public class MaintainCapacity {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>(20);

        set.add(1);
        set.add(2);

        System.out.println(set.size());
    }
}
// 1. You specified initial capacity as 20
//          HashSet<Integer> set = new HashSet<>(20);
//
//          You might expect Java to create an array of 20 buckets.
//              But that's not what happens.
// This happens because HashSet internally uses HashMap, and HashMap always maintains its capacity as a power of 2.
//         i.e :- 1, 2, 4, 8, 16, 32, 64, 128...

//  Since 20 is not a power of 2, HashMap rounds it up to the next power of 2 when allocating its internal table.
//      20 --> 32
//  Therefore, the bucket array has 32 positions.

