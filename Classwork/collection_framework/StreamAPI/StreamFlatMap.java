package collection_framework.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamFlatMap {
    public static void main(String[] args) {
        List<List<String>> list = Arrays.asList(
                Arrays.asList("Bangalore", "Chennai", "Hyderabad"),
                Arrays.asList("Mumbai", "Pune", "Nagpur"),
                Arrays.asList("Delhi", "Noida", "Gurgaon"),
                Arrays.asList("Kolkata", "Patna", "Bhubaneswar")
        );

        System.out.println(list);

//        first convert 2D array/list to 1D --> flatMap(2D) --> 1D
        Stream<String> convert = list.stream().flatMap(l -> l.stream());

        list.stream().flatMap(l -> l.stream()).filter(c -> c.startsWith("B")).forEach(p -> System.out.println(p));
    }
}
