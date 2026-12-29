package collection_framework.StreamAPI.Groupingby;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Group employees based on their salary.
 * */
public class StreamGroupEmpBasedOnSalary {
    public static void main(String[] args) {
        Employee2 e1 = new Employee2("EMP101", "Raaj", "Backend", 25000);
        Employee2 e2 = new Employee2("EMP102", "Alice", "Frontend", 35000);
        Employee2 e3 = new Employee2("EMP103", "Bob", "Backend", 25000);
        Employee2 e4 = new Employee2("EMP104", "Chandan", "Frontend", 40000);
        Employee2 e5 = new Employee2("EMP105", "Danish", "Full Stack", 40000);

        List<Employee2> list = Arrays.asList(e1, e2, e3, e4, e5);

        Map<Double, List<String>> res = list.stream()
                                        .collect(Collectors.groupingBy(grp -> grp.getSalary(),
                                         Collectors.mapping(emp -> emp.getName(), Collectors.toList())));

        System.out.println(res);
    }
}

class Employee2 extends Employee{
    double salary;

    public Employee2(String id, String name, String department, double salary) {
        super(id, name, department);
        this.salary = salary;
    }

    public double getSalary(){
        return salary;
    }

}
