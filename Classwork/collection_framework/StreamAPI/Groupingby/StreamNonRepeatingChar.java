package collection_framework.StreamAPI.Groupingby;

import java.util.stream.Collectors;

/**
 * Find all non-repeating characters from a String
 * */
public class StreamNonRepeatingChar {
    public static void main(String[] args) {
        String str = "acabdbe";

//        before that instead of entrySet() i use values(). (WRONG). bcz it will give me count only not character who has count 1
//        after that i use entrySet() which will give me Set<Map.entry<K, V>>. And i can easily filter who has value == 1 get the character
        str.chars().mapToObj(ch -> (char) ch)
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() == 1)
                .forEach(entry -> System.out.println(entry.getKey()));
    }
}
