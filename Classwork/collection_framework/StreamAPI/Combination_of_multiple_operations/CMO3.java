package collection_framework.StreamAPI.Combination_of_multiple_operations;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Convert all names into uppercase, filter names whose length is greater than 4, and collect them.
 * */
public class CMO3 {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("john", "alexander", "smith", "raj");

        List<String> res = list.stream()
                .filter(s -> s.length() > 4)
                .map(u -> u.toUpperCase())
                .collect(Collectors.toList());

        System.out.println(res);
    }
}
