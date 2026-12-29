package collection_framework.StreamAPI.CheckUsingStream;

import java.util.Arrays;
import java.util.List;

/**
 * check the element exist in list which is starting with "M"
 * */
public class Stream6 {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Raaj", "MD", "Mohan", "Binod");

        boolean res = list.stream()
                        .map(map -> map.toLowerCase())
                        .anyMatch(s -> s.startsWith("M"));

        boolean res2 = list.stream()
                        .map(map -> map.toLowerCase()) // normalize the string values
                        .filter(s -> s.startsWith("m"))
                        .findFirst() // return Optional<String>
                        .isPresent(); // Optional class method. so we can apply here

        System.out.println(res2);
    }
}
