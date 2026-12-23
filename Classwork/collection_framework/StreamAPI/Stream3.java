package collection_framework.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

/**
 * what if I call terminal operation twice
 * */
public class Stream3 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(3, 56, 2, 34, 6);

//        find the odd number then count
        Stream<Integer> stream = list.stream();

        long res = stream.filter(n -> n % 2 != 0).count();

        System.out.println(res);

//        once terminate never use that same stream
//        will get exception :- .IllegalStateException: stream has already been operated upon or closed
        stream.forEach(r -> System.out.println(r));
    }
}
