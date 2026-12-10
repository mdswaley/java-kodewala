package collection_framework.set.TreeSet;

import java.util.Set;
import java.util.TreeSet;

public class LowerAndHigherMethod {
    public static void main(String[] args) {
        TreeSet<Integer> set = new TreeSet<>();

        set.add(30);
        set.add(20);
        set.add(40);
        set.add(50);

//       Note :- lower() and higher() are TreeSet class extra methods. so if you use Set interface reference it will not work.
        System.out.println(set.lower(30)); // op:- 20 (lower than 30)
        System.out.println(set.higher(30)); // op:- 40 (higher than 30)
    }
}
