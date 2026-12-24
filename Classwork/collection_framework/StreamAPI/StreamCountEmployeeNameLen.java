package collection_framework.StreamAPI;

import java.util.Arrays;
import java.util.List;

/**
 * Count the names whose length is greater than 5.
 * */
public class StreamCountEmployeeNameLen {
    public static void main(String[] args) {
        Employee e1 = new Employee(101, "Raaj", 23000);
        Employee e2 = new Employee(102, "MD", 45000);
        Employee e3 = new Employee(103, "Swaley", 12990);
        Employee e4 = new Employee(104, "Alice", 30000);
        Employee e5 = new Employee(105, "Bob", 54000);

        List<Employee> employees = Arrays.asList(e1, e2, e3, e4, e5);

        long res = employees.stream().map(e -> e.getName()).filter(e -> e.length() > 3).count();

        System.out.println(res);
    }
}
