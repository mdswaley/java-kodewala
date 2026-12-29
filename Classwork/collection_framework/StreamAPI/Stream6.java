package collection_framework.StreamAPI;

import java.util.Arrays;
import java.util.List;

/**
 * check the element exist starting with "M"
 * */
public class Stream6 {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Raaj", "MD", "Mohan", "Binod");

        boolean res = list.stream()
                .anyMatch(s -> s.startsWith("M"));

        System.out.println(res);
    }
}
