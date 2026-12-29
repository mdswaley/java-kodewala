package collection_framework.StreamAPI.Groupingby;

import java.util.stream.Collectors;

/**
 * Find the character that occurs the maximum number of times in a String.
 * */
public class StreamFindCharacterOccursMaxTime {
    public static void main(String[] args) {
        String str = "Rbbaaj";

//        1. Sort characters by frequency in descending order.
//        2. If two characters have the same frequency, sort them alphabetically (ascending order).
//        3. Return the first character.

        str.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c ->c, Collectors.counting()))
                .entrySet()
                .stream()
                .sorted((a, b) -> {
                    int res = Long.compare(b.getValue(), a.getValue());

                    if (res == 0){
                        return Character.compare(a.getKey(), b.getKey());
                    }

                    return res;
                })
                .limit(1)
                .forEach(p -> System.out.println(p.getKey()));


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
                .limit(1);
//                .forEach(p -> System.out.println(p.getKey()));
    }
}
