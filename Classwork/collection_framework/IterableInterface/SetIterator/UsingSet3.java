package collection_framework.IterableInterface.SetIterator;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class UsingSet3 {
    public static void main(String[] args) {
        Set<String> set = new HashSet<>();

        set.add("Java");
        set.add("Python");
        set.add("Spring");

        System.out.println(set);

//        Order :- [Java, Spring, Python]

        Iterator<String> itr = set.iterator();

        while (itr.hasNext()) {
            String value = itr.next(); // 1) Java --> cursor (Spring); 2) Spring --> cursor (Python) 3) Python --> cursor (End)
//            IMP :- we are not getting ConcurrentModificationException. Bcz next() or cursor already reach to the end

            System.out.println(value);

//           IMP :- Here we remove last element from the set.
//                  Make it "Spring". will get ConcurrentModificationException. Bcz sill elements are left.
            if (value.equals("Spring")) { // 1) false (for Java); 2) false (for Spring); 3) true (for Python)
                set.remove(value); // 4) remove from the set
            }
        }

        System.out.println(set);
    }
}
