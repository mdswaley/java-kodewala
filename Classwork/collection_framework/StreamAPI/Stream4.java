package collection_framework.StreamAPI;

import java.util.Arrays;
import java.util.List;

/**
 * Find the sum of all numbers in a list.
 * */
public class Stream4 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 4, 2, 5, 10, 32, 7);

//       list.stream() --> return Stream
//        mapToInt()   --> convert Stream<Integer> into IntStream
//        sum() --> calculate sum of elements
        int res = list.stream().mapToInt(n -> n).sum();

        System.out.println(res);

    }
}
