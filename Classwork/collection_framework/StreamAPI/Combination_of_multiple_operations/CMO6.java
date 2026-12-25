package collection_framework.StreamAPI.Combination_of_multiple_operations;

import java.util.Arrays;
import java.util.List;

/**
 * Count total unique skills across all employees.
 * */
public class CMO6 {
    public static void main(String[] args) {
        Employee2 e1 = new Employee2("MD", 21000, Arrays.asList("Java", "Python"));
        Employee2 e2 = new Employee2("Rahul", 25000, Arrays.asList("Java", "C"));
        Employee2 e3 = new Employee2("Amit", 30000, Arrays.asList("Rust", "Docker"));
        Employee2 e4 = new Employee2("Priya", 35000, Arrays.asList("C++", "Python"));
        Employee2 e5 = new Employee2("Sneha", 28000, Arrays.asList("Java", "Python", "Rust"));

        List<Employee2> employee2s = Arrays.asList(e1, e2, e3, e4, e5);

//        Problem with map: map() returns a Stream<List<String>>. Therefore,
//        distinct() checks duplicate skill lists, not individual skills.

//        Need flatMap() to flatten all employees' skill lists into a single Stream of strings.
        long res = employee2s.stream()
                .flatMap(s -> s.getSkills().stream()) //flatMap:- s.getSkills() --> List<String> --> Stream<String>
                .distinct().count();

        System.out.println(res);
    }
}

class Employee2 extends Employee{
    List<String> skills;

    public Employee2(String name, double salary, List<String> skills) {
        super(name, salary);
        this.skills = skills;
    }

    public List<String> getSkills() {
        return skills;
    }
}
