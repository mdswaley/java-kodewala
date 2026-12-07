package collection_framework.set.TreeSet;

import java.util.Set;
import java.util.TreeSet;

public class TreeSet2 {
    public static void main(String[] args) {
        Set<Employee> set = new TreeSet<>();

        set.add(new Employee());
        set.add(new Employee());
        set.add(new Employee());

        System.out.println(set.size());
    }
}

// if you add custom object in TreeSet
// need to implement Comparable interface
// Otherwise it will give ClassCastException
// Before that we can add City. Bcz String class already implement Comparable interface
class Employee implements Comparable{

//    if it returns : 0. Then all the elements are equal. so the size of set will be 1(duplicate not allowed).
//    if it returns : -1. That means the current object is smaller than the compared object. so current object comes before compared object.
//              - it doesn't mean that objects are equals. Different object can be stored.
//    if it returns : +1. That means the current object is greater than the compared object. so current object to come after the compared object.
//              - Different object can be stored.
    @Override
    public int compareTo(Object o) {
        return 0;
    }
}
