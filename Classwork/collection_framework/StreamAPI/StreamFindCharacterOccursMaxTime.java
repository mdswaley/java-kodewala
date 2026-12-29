package collection_framework.StreamAPI;

import java.util.stream.Collectors;

/**
 * Find the character that occurs the maximum number of times in a String.
 * */
public class StreamFindCharacterOccursMaxTime {
    public static void main(String[] args) {
        String str = "Rbbaaj";

//        str.chars().mapToObj(c -> (char) c)
//                .collect(Collectors.groupingBy(c ->c, Collectors.counting()))
//                .entrySet()
//                .stream()
//                .sorted((a, b) -> Long.compare(b.getValue(), a.getValue()))
//                .limit(1)
//                .forEach(p -> System.out.println(p.getKey()));

//        1. Sort characters by frequency in descending order.
//        2. If two characters have the same frequency, sort them alphabetically (ascending order).
//                          (no need to modify bcz mapToObj store the character in sequence. bcz of ascii value
//        3. Return the first character.


//        If two characters have the same frequency, sort them alphabetically (descending order).
//        here we need to modify the sorted() and add condition. when compare return 0, means 2
//        different character having same count. Then sort them in descending order
        str.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c ->c, Collectors.counting()))
                .entrySet()
                .stream()
                .sorted((a, b) ->{
                    int res = Long.compare(b.getValue(), a.getValue());

                    if (res == 0){
                        return Character.compare(b.getKey(), a.getKey());
                    }

                    return res;
                })
                .limit(1)
                .forEach(p -> System.out.println(p.getKey()));
    }
}
