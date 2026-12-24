package collection_framework.StreamAPI;

import java.util.Arrays;
import java.util.List;

public class StreamLimit {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Bangalore", "Chennai", "Hyderabad", "Bangalore");

//        take only first 3 element
        list.stream().limit(3).forEach(p -> System.out.println(p));
    }
}
