package collection_framework.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Given a list of employees, extract only their employee names.
 * */
public class StreamGetEmployeeName {
    public static void main(String[] args) {
        Employee e1 = new Employee(101, "Raaj", 23000);
        Employee e2 = new Employee(102, "MD", 45000);
        Employee e3 = new Employee(103, "Swaley", 12990);

        List<Employee> employees = Arrays.asList(e1, e2, e3);

        List<String> res = employees.stream().map(e -> e.getName()).collect(Collectors.toList());

        System.out.println(res);
    }
}

class Employee{
    int id;
    String name;
    int salary;

    Employee(int id, String name, int salary){
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public int getSalary() {
        return salary;
    }

    public String getName() {
        return name;
    }
}
