package collection_framework.StreamAPI;

import java.util.Arrays;
import java.util.List;

/**
 * Sort employees based on their experience in descending order.
 * */
public class StreamSortEmployeeExpDec {
    public static void main(String[] args) {
        Employee2 e1 = new Employee2(101, "Raaj", 23000, 2);
        Employee2 e2 = new Employee2(102, "MD", 45000, 1);
        Employee2 e3 = new Employee2(103, "Swaley", 12990, 5);
        Employee2 e4 = new Employee2(104, "Swaley", 61000, 3);

        List<Employee2> employee2s = Arrays.asList(e1, e2, e3, e4);

        employee2s.stream().sorted((a, b) -> b.getExp() - a.getExp()).forEach(p -> System.out.println(p));
    }
}

class Employee2 extends Employee{
    int experience;

    Employee2(int id, String name, int salary, int experience) {
        super(id, name, salary);
        this.experience = experience;
    }

    public int getExp() {
        return experience;
    }

    @Override
    public String toString(){
        return "Employee id : "+id+" name : "+name+" salary : "+salary+" experience : "+experience;
    }
}
