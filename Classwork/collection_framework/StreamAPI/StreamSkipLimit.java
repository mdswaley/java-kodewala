package collection_framework.StreamAPI;

import java.util.Arrays;
import java.util.List;

/**
 * Skip the first 2 elements and get the next 3 elements.
 * */
public class StreamSkipLimit {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10, 20, 30, 40, 50, 60, 70);

        list.stream().skip(2).limit(3).forEach(p -> System.out.println(p));
    }
}
