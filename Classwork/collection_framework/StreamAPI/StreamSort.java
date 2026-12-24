package collection_framework.StreamAPI;

import java.util.Arrays;
import java.util.List;

public class StreamSort {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Bangalore2", "Chennai", "Hyderabad", "Bangalore1", "Goa");

//        Sort the element
        list.stream().sorted().forEach(p -> System.out.println(p));

//        sort by length (ascending order)
        System.out.println("\nNatural order sorting\n");
        list.stream().sorted((a, b) -> a.length() - b.length()).forEach(p -> System.out.println(p));

//        sort by length (descending order)
        System.out.println("\nReverse order sorting\n");
        list.stream().sorted((a, b) -> b.length() - a.length()).forEach(p -> System.out.println(p));

    }
}
