package collection_framework.StreamAPI;

import java.util.Arrays;
import java.util.List;

public class StreamFind2ndHighestSalary {
    public static void main(String[] args) {
        List<Integer> salaries = Arrays.asList(25000, 30000, 35000,
                                45000, 28000, 45000, 39000,
                                55000, 22000, 25000);

//        find the 2nd highest salary -> Nth highest
//        int res = salaries.stream()
//                .distinct()
//                .sorted((a, b) -> b - a)
//                .skip(1)
//                .findFirst().orElse(null);

//        or
        salaries.stream()
                .distinct()
                .sorted((a, b) -> b - a)
                .skip(1)
                .limit(1).forEach(p -> System.out.println(p));

//        System.out.println(res);
    }
}
