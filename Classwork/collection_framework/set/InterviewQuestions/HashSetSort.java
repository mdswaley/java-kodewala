package collection_framework.set.InterviewQuestions;

import java.util.*;

public class HashSetSort {
//    Q) if we want to store element in HashSet with maintaining uniqueness and sorting
//    A -> Use HashSet to store the element and override equals and hasCode for uniqueness
//      1 -> Use ArrayList for sorting (Collections.sort(need list type and return Comparable).
//              Employee class must implement Comparable interface
//      2 -> Use TreeSet for sorting (Already maintain ordered)
    public static void main(String[] args) {
        Employee e1 = new Employee("Raaj");
        Employee e2 = new Employee("Parth");
        Employee e3 = new Employee("Abhi");
        Employee e4 = new Employee("Bob");
        Employee e5 = new Employee("Abhi");

        Set<Employee> set = new HashSet<>();

        set.add(e1);
        set.add(e2);
        set.add(e3);
        set.add(e4);
        set.add(e5);

        Set<Employee> treeSet = new TreeSet<>(set);

        System.out.println(treeSet);
    }
}

class Employee implements Comparable<Employee>{
    String name;

    public Employee(String name){
        this.name = name;
    }

    @Override
    public int hashCode(){
        return this.name.hashCode();
    }

    @Override
    public boolean equals(Object o){
        Employee e2 = (Employee) o;
        return this.name.equals(e2.name);
    }

    @Override
    public int compareTo(Employee o) {
        return this.name.compareTo(o.name);
    }

    @Override
    public String toString(){
        return this.name+" ";
    }
}
