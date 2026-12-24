package collection_framework.StreamAPI;

import java.util.Arrays;
import java.util.List;

/**
 * Given a list of integers, create a new list containing the square of each number.
 * */
public class StreamSquareElement {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);

        list.stream().map(e -> e * e).forEach(p -> System.out.println(p));
    }
}
