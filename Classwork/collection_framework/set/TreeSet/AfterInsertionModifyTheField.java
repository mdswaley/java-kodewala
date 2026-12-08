package collection_framework.set.TreeSet;

import java.util.Set;
import java.util.TreeSet;

public class AfterInsertionModifyTheField {
    public static void main(String[] args) {
        Set<Employee1> employees = new TreeSet<>();

        Employee1 e1 = new Employee1(42);
        Employee1 e2 = new Employee1(24);
        Employee1 e3 = new Employee1(55);

        employees.add(e1);
        employees.add(e2);
        employees.add(e3);

        System.out.println(employees); // [ 24,  42,  55]

        // Modifying the field used by compareTo()
        e1.age = 20;

        System.out.println(employees); // [ 24,  20,  55] not arrange properly.
        // bcz after modifying the field we haven't call compareTo()

//        when you modify age later:
//          - TreeSet does not know that the field has changed.
//          - It does not automatically rearrange the tree.
//          - The object remains at its original tree position.

        // Searching for the modified object
        System.out.println(employees.contains(new Employee1(42))); // false. bcz 42 is modified with 20

//        if employees.contains(e1); // e1 = 20
//        Conceptually, it performs comparisons:
//          1. Search for age 20.
//          2. Compare 20 with the root's current age (20).
//          3. compareTo() returns 0.
//          4. TreeSet considers the element found. (True)
    }
}

class Employee1 implements Comparable<Employee1>{
    int age;

    Employee1(int age){
        this.age = age;
    }


    @Override
    public int compareTo(Employee1 o) {
        return Integer.compare(this.age, o.age);
    }

    @Override
    public String toString(){
        return " "+this.age;
    }
}
