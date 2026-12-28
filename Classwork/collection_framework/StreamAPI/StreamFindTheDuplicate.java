package collection_framework.StreamAPI;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Find the duplicate string from list
 * */
public class StreamFindTheDuplicate {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Bangalore", "Chennai", "Bangalore", "Hyd", "Pune", "Hyd");

//        list.stream()
//                .filter(str -> list.indexOf(str) != list.lastIndexOf(str))
//                .forEach(p -> System.out.println(p));

        Set<String> set = new HashSet<>();

//        set.add() --> return false if element already exist
        list.stream().filter(s -> !set.add(s)).forEach(p -> System.out.println(p));
    }
}
