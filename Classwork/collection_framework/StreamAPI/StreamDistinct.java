package collection_framework.StreamAPI;

import java.util.Arrays;
import java.util.List;

public class StreamDistinct {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Bangalore", "Chennai", "Hyderabad", "Bangalore");

//        Remove the duplicate
        list.stream().distinct().forEach(p -> System.out.println(p));
    }
}
