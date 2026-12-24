package collection_framework.StreamAPI;

import java.util.Arrays;
import java.util.List;

/**
 * Given a list of employees, find employees whose salary is greater than 22,000.
 * */
public class StreamEmployeeSalaryGreaterThan {
    public static void main(String[] args) {
        Employee e1 = new Employee(101, "Raaj", 23000);
        Employee e2 = new Employee(102, "MD", 45000);
        Employee e3 = new Employee(103, "Swaley", 12990);
        Employee e4 = new Employee(104, "Alice", 30000);

        List<Employee> employees = Arrays.asList(e1, e2, e3, e4);

        employees.stream().map(e -> e.getSalary()).filter(e -> e > 22000).forEach(p -> System.out.println(p));
    }
}
