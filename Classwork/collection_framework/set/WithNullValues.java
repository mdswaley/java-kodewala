package collection_framework.set;

import java.util.HashSet;

public class WithNullValues {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>();

        set.add(null);
        set.add(null);
        set.add("Java");
        set.add("Spring");
        set.add(null);

        System.out.println(set.size()); // 3
        System.out.println(set);
    }
}
// Questions:
// 1. How many null values will be stored? --> 1

// 2. Why does HashSet allow null?
//      A -> HashSet allows one null element because its internal implementation uses a HashMap, which allows one null key.
//      Internally, HashSet stores elements as keys in a HashMap.
//   Why only one null?
//      Because HashSet doesn't allow duplicate elements. Since null is also treated as a key,
//      adding it again doesn't create another entry.

// 3. Does null always occupy bucket index 0?
//    A -> Yes, in standard Java HashMap implementation (want to check --> HashMap class find hash() check the condition)

// //        2. if 2 objects has same hashCode(JVM return same hashCode) then those objects may or may not be equal.
//        String s3 = "Aa";
//        String s4 = "BB";
//
//        System.out.println(s3.equals(s4));
//        System.out.println(s3.hashCode()+ " , "+s4.hashCode());
// if you not maintain this contract. Then hashing based collection may not work as expected.
// --> uniqueness
// --> time complexity
// those may not function as exact we want.
