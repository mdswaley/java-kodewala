package collection_framework.StreamAPI.Combination_of_multiple_operations;


import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Given a list of employees:
 * - Filter employees whose salary is greater than 30,000.
 * - Sort them by salary in descending order.
 * - Extract employee names.
 * - Collect the names into a list.
 *
 */
public class CMO5 {
    public static void main(String[] args) {
        Employee e1 = new Employee("MD", 21000);
        Employee e2 = new Employee("Rahul", 25000);
        Employee e3 = new Employee("Amit", 30000);
        Employee e4 = new Employee("Priya", 35000);
        Employee e5 = new Employee("Sneha", 28000);
        Employee e6 = new Employee("Vikash", 40000);
        Employee e7 = new Employee("Ankit", 45000);
        Employee e8 = new Employee("Neha", 32000);
        Employee e9 = new Employee("Rohit", 50000);
        Employee e10 = new Employee("Pooja", 38000);
        Employee e11 = new Employee("Vikash", 42000);

        List<Employee> employees = Arrays.asList(e1, e2, e3, e4, e5, e6, e7, e8, e9, e10, e11);

//        1st Approach
//       in this approach if we have duplicate entry in employee name that is not handel
        List<String> res = employees.stream()
                .filter(e -> e.getSalary() > 30000)
                .sorted((a, b) -> Double.compare(b.getSalary(), a.getSalary()))
                .map(m -> m.getName()).collect(Collectors.toList());


//        2nd Approach
//        in this approach we maintain uniqueness using toMap.
//        toMap :- convert stream to Map<K, V>
//        toMap(key type, value type, mergeFunction)
//        key type is employee name
//        value type is Employee object
//        merge function handles duplicate keys when two employees have the same name.
//              If their salaries are different, the employee with the higher salary is retained or added.
        List<String> res2 = employees.stream()
                .filter(e -> e.getSalary() > 30000)
                .collect(Collectors.toMap(
                        e -> e.getName(),
                        e -> e,
                        (currEmp, nextEmp) -> currEmp.getSalary() > nextEmp.getSalary() ? currEmp : nextEmp
                ))
                .values()
                .stream()
                .sorted((a, b) -> Double.compare(b.getSalary(), a.getSalary()))
                .map(m -> m.getName())
                .collect(Collectors.toList());

//        3rd Approach
        Set<String> set = new HashSet<>();

        List<String> res3 = employees.stream()
                .filter(e -> e.getSalary() > 30000)
                .filter(e -> set.add(e.getName()))
                .sorted((a, b) -> Double.compare(b.getSalary(), a.getSalary()))
                .map(m -> m.getName())
                .collect(Collectors.toList());


//        System.out.println(res);
        System.out.println(res2);
//        System.out.println(res3);
    }
}

class Employee {
    String name;
    double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Employee name : " + name + " salary : " + salary;
    }
}
