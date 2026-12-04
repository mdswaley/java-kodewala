package collection_framework.set;

import java.util.HashSet;

public class DifferentObjSameHashCode {
    public static void main(String[] args) {
        HashSet<Employee> set = new HashSet<>();

        set.add(new Employee(101));
        set.add(new Employee(102));
        set.add(new Employee(103));

        System.out.println(set.size()); // without override equals() --> o/p 3
//                                        with override equals()  --> o/p 1
    }
}

// Here is the important distinction:
//- hashCode() helps identify the bucket.
//- equals() determines whether two objects are equal.
//You have overridden hashCode() but haven't overridden equals().

//Therefore, Java uses the default equals() implementation inherited from the Object class,
// which compares object references.
//
//Since all three objects are different objects, they are not equal.

// Note :-
// if you override equals() then there will be only object created.

class Employee {
    int id;

    Employee(int id){
        this.id = id;
    }

    @Override
    public int hashCode(){
        return 100;
    }

//    @Override
//    public boolean equals(Object a){
//        return true;
//    }
}
