package collection_framework.StreamAPI;

import java.util.Arrays;
import java.util.List;

public class StreamSkip {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Bangalore", "Chennai", "Hyderabad", "Bangalore");

//        do not take first N element. N = 2
//        skip :- "Bangalore" and "Chennai"
        list.stream().skip(2).forEach(p -> System.out.println(p));
    }
}
