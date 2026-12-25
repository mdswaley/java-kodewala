package collection_framework.StreamAPI.Combination_of_multiple_operations;

import java.util.Arrays;
import java.util.List;

/**
 * Find all numbers greater than 10, sort them in descending order, and get the first 3 numbers.
 * */
public class CMO2 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(5, 20, 15, 40, 10, 30);

        list.stream()
                .filter(n -> n > 10)
                .sorted((a, b) -> b - a)
                .limit(3)
                .forEach(p -> System.out.println(p));
    }
}
