package collection_framework.StreamAPI.ParallelStream;

import java.util.Arrays;
import java.util.List;

public class ParallelStreamWork {
    public static void main(String[] args) {
        List<String> cities = Arrays.asList("Chennai", "Bangalore", "Hydrabad", "Agra");

//        stream()
//        1) maintain sequence data
//        2) single threaded program
//        3) slow for large data
//        4) Generally uses a Spliterator internally for traversing elements.

        cities.stream()
                .map(c -> c.toUpperCase())
                .forEach(p -> System.out.println(p+" executing by : "+Thread.currentThread().getName()));

//      parallelStream()
//      1) maintain nonsequence data
//      2) multithreaded program (main and other worker threads)
//      3) fast for large data. Bcz of multiple thread perform particular task
//      4) Also uses a Spliterator, but it additionally uses the trySplit() method
//              to divide the data into smaller parts for parallel processing. (using Spliterator.trySplit())
        cities.parallelStream()
                .map(c -> c.toUpperCase())
                .forEach(p -> System.out.println(p+" executing by : "+Thread.currentThread().getName()));
    }
}
