package collection_framework.set;

import java.util.HashSet;

public class HashCodeCollision {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();

        set.add(1);
        set.add(17);
        set.add(33);
        set.add(49);

        System.out.println(set.size());
    }
}

// Questions:
//- Do these values have the same bucket index?
//  A -> All four have the same bucket index: 1. This is called a Hash Collision.

//- Does the HashSet store all four elements?
//  A -> Yes!
//          Why?
//          Because having the same bucket index doesn't mean having the same value.
//          All four elements are different.
//          Note :- All the elements are represent in linked-list of the bucket index: 1.

//- How does equals() help?
//  A -> When you insert an element into an occupied bucket, HashSet checks whether an existing
//       element is equal to the new element.

//          For example, when inserting 17:
//              1. Calculate its hash code.
//              2. Find bucket index 1.
//              3. Find an existing element in that bucket (1).
//              4. Compare using equals().
//              5. Integer.valueOf(1).equals(Integer.valueOf(17)) returns false.
//              6. Therefore, insert 17.
//         The same process happens for 33 and 49.