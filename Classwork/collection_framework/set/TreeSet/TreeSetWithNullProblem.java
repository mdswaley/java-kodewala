package collection_framework.set.TreeSet;

import java.util.Set;
import java.util.TreeSet;

public class TreeSetWithNullProblem {
    public static void main(String[] args) {
        Set<Integer> set = new TreeSet<>();

        set.add(10);
        set.add(32);
        set.add(21);
        set.add(32);
        set.add(null); // nullPointerException. BCZ TreeSet sort the element using compareTo() in Comparable interface

//      When TreeSet tries to compare null with an existing
//      element, it cannot invoke compareTo() on null.

        System.out.println(set);
    }
}
