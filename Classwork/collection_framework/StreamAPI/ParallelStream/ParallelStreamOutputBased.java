package collection_framework.StreamAPI.ParallelStream;

import java.util.Arrays;
import java.util.List;

public class ParallelStreamOutputBased {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10, 30, 20, 40, 50);

//      convert stream() to parallelStream(). so op is not sequential
//        list.stream()
//                .parallel()
//                .forEach(p -> System.out.println(p+" "+Thread.currentThread().getName()));

//        convert parallelStream() to stream(). so op is sequential

        list.parallelStream()
                .sequential()
                .forEach(num -> System.out.println(num));
    }
}
