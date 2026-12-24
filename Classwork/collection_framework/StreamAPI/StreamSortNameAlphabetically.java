package collection_framework.StreamAPI;

import java.util.Arrays;
import java.util.List;

/**
 * Sort a list of names alphabetically.
 * */
public class StreamSortNameAlphabetically {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("MD", "Raaj", "Alice", "Bob", "Zak");

        list.stream().sorted().forEach(p -> System.out.println(p));
    }
}
