package collection_framework.StreamAPI;

import java.util.Arrays;
import java.util.List;

/**
 * Find the maximum and minimum number from a list.
 * */
public class Stream5 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 4, 2, 5, 10, 32, 7);

        int max = list.stream().mapToInt(n -> n).max().getAsInt();

        int min = list.stream().mapToInt(n -> n).min().getAsInt();

        System.out.println("Maximum element in list : "+max);
        System.out.println("Minimum element in list : "+min);
    }
}
