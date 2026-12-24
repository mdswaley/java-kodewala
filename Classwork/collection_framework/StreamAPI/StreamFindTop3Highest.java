package collection_framework.StreamAPI;

import java.util.Arrays;
import java.util.List;

/**
 * Find the top 3 highest numbers from a list using sorted() and limit().
 * */
public class StreamFindTop3Highest {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10, 50, 20, 90, 30, 80);

        list.stream().sorted((a, b) -> b - a).limit(3).forEach(p -> System.out.println(p));
    }
}
