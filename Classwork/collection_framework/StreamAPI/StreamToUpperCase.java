package collection_framework.StreamAPI;

import java.util.Arrays;
import java.util.List;

/**
 * Given a list of names, convert all names into uppercase.
 * */
public class StreamToUpperCase {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("john", "alex", "smith");

        list.stream().map(e -> e.toUpperCase()).forEach(p -> System.out.println(p));
    }
}
