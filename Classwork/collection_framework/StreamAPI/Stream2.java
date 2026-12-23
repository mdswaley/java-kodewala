package collection_framework.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Stream2 {
    public static void main(String[] args) {
//        Task: find out even number from given list of integer and then multiply by 5.
//        Also you can count the number as well(total) / print

        List<Integer> input = Arrays.asList(32, 22, 11, 3, 4, 6, 9, 10);

//        If you want to print the list after multiply by 5
        List<Integer> output = input.stream().filter(n -> n % 2 == 0).map(mul -> mul * 5).collect(Collectors.toList());

//        if you don't want to collect. Just simple print
        input.stream().filter(n -> n % 2 == 0).map(mul -> mul * 5).forEach(n -> System.out.println(n));

//        if you want to print count of number after filter and map
        long res = input.stream().filter(n -> n % 2 == 0).map(mul -> mul * 5).count();

        System.out.println(output);
        System.out.println(res);
    }
}
