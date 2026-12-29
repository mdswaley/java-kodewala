package collection_framework.StreamAPI.Groupingby;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Given a list of employees, group employees by their department.
 * */
public class StreamGroupingByDepartment {
    public static void main(String[] args) {
        Employee e1 = new Employee("EMP101", "Raaj", "Backend");
        Employee e2 = new Employee("EMP102", "Alice", "Frontend");
        Employee e3 = new Employee("EMP103", "Bob", "Backend");
        Employee e4 = new Employee("EMP104", "Chandan", "Frontend");
        Employee e5 = new Employee("EMP105", "Danish", "Full Stack");

        List<Employee> listEmp = Arrays.asList(e1, e2, e3, e4, e5);

//        mapping() is to transform each element before collecting it into the final collection.
//        without mapping() :- you will get List of Employees. But we need Department map with emp id only
//        with mapping() :- extracts only employee IDs before collecting them into a List.

        Map<String, List<String>> res = listEmp.stream()
                                        .collect(Collectors.groupingBy(emp -> emp.getDepartment(),
                                         Collectors.mapping(emp -> emp.getId(), Collectors.toList())));

        System.out.println(res);

    }
}

class Employee{
    String id;
    String name;
    String department;

    public Employee(String id, String name, String department){
        this.id = id;
        this.name = name;
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public String getDepartment() {
        return department;
    }

}
