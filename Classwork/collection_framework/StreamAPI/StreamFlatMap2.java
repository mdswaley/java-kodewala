package collection_framework.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Given a nested list of cities, flatten it into a single list and filter cities whose names have more than 5 characters.
 * */
public class StreamFlatMap2 {
    public static void main(String[] args) {

        List<List<String>> cities = Arrays.asList(
                Arrays.asList("Delhi", "Mumbai"),
                Arrays.asList("Bangalore", "Pune"),
                Arrays.asList("Chennai", "Hyderabad")
        );

        List<String> res = cities.stream()
                .flatMap(map -> map.stream())
                .filter(s -> s.length() > 5)
                .collect(Collectors.toList());

        System.out.println(res);
    }
}
