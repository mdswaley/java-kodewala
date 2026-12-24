package collection_framework.StreamAPI;

import java.util.Arrays;
import java.util.List;

/**
 * Given a list of integers, add 10 to every element.
 * */
public class StreamAddElement {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(5, 10, 15, 20);

        list.stream().map(e -> e + 10).forEach(p -> System.out.println(p));
    }
}
