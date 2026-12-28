package collection_framework.StreamAPI.Groupingby;

import java.util.HashSet;
import java.util.Set;

/**
 * Given a String, find all duplicate characters using Stream API.
 * */
public class StreamFindDuplicateCharacter {
    public static void main(String[] args) {
        String str = "abacdb";

        Set<Character> set = new HashSet<>();

        str.chars()
                .mapToObj(ch -> (char) ch)
                .filter(s -> !set.add(s))
                .forEach(p -> System.out.println(p));

    }
}
