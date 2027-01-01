package collection_framework.IterableInterface;

import java.util.Arrays;
import java.util.List;
import java.util.Spliterator;

public class SpliteratorEx {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10, 20, 30, 40, 50, 60);

        Spliterator<Integer> spi = list.spliterator();

        Spliterator<Integer> splitData = spi.trySplit();

//        split the data into small part
        splitData.forEachRemaining(n -> System.out.println(n));

        System.out.println("Remaining element");
        spi.forEachRemaining(n -> System.out.println(n));
    }
}
