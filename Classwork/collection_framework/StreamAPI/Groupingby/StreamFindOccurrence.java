package collection_framework.StreamAPI.Groupingby;

import java.util.Map;
import java.util.stream.Collectors;

public class StreamFindOccurrence {
    public static void main(String[] args) {
        String str = "HelloWorld";

        Map<Character, Long> res = str.chars() // will give you ascii values of the characters
                .mapToObj(ch -> (char) ch) // back to character value Stream
                .collect(Collectors.groupingBy(c -> c, Collectors.counting())); // grouping key = Character, value = count of that character

        System.out.println(res);
    }
}
