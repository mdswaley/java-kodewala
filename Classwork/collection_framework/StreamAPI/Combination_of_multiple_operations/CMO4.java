package collection_framework.StreamAPI.Combination_of_multiple_operations;

import java.util.Arrays;
import java.util.List;

/**
 * Find the second-highest distinct number from a list using Stream API.
 * */
public class CMO4 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10, 20, 30, 40, 40, 50);

        list.stream()
                .distinct()
                .sorted((a, b) -> b - a)
                .skip(1)
                .limit(1)
                .forEach(p -> System.out.println(p));
    }
}
