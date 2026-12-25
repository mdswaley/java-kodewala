package collection_framework.StreamAPI.Combination_of_multiple_operations;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Find the square of all even numbers and collect the result.
 * */
public class CMO1 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6);

        List<Integer> res = list.stream()
                .filter(n -> n % 2 == 0)
                .map(sq -> sq * sq)
                .collect(Collectors.toList());

        System.out.println(res);
    }
}
