package collection_framework.StreamAPI.ParallelStream;

import java.util.Arrays;
import java.util.List;

public class ParallelStreamPrintOrdered {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10, 20, 30, 40, 50);

//        forEachOrdered() ensures that the elements are consumed in their original encounter order.
//        Important: forEachOrdered() may reduce the performance benefits of parallel processing
//                  because it must preserve the encounter order.

//        Encounter Order means the order in which elements are originally arranged (List) or encountered in a data source.
        list.parallelStream().forEachOrdered(p -> System.out.println(p));
    }
}
