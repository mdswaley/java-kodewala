package collection_framework.StreamAPI.Groupingby;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Find the highest-paid employee from each department.
 * */
public class StreamFindHighestPaidEmpGrpDep {
    public static void main(String[] args) {
        Employee2 e1 = new Employee2("EMP101", "Raaj", "Backend", 25000);
        Employee2 e2 = new Employee2("EMP102", "Alice", "Frontend", 35000);
        Employee2 e3 = new Employee2("EMP103", "Bob", "Backend", 38000);
        Employee2 e4 = new Employee2("EMP104", "Chandan", "Frontend", 32000);
        Employee2 e5 = new Employee2("EMP105", "Danish", "Full Stack", 40000);

        List<Employee2> list = Arrays.asList(e1, e2, e3, e4, e5);

        Map<String, Optional<Double>> res = list.stream()
                                                .collect(Collectors.groupingBy(
                                                    emp -> emp.getDepartment(),
                                                Collectors.mapping(emp -> emp.getSalary(),
                                                Collectors.maxBy((a, b) -> Double.compare(a, b))
                                        )));

         System.out.println(res);
    }
}
