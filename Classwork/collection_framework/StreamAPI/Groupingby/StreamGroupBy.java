package collection_framework.StreamAPI.Groupingby;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Group by city name using length
 * */
public class StreamGroupBy {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Hyderabad", "Mumbai", "Bangalore",
                "Chennai", "Mysore", "Goa", "Ahmedabad", "Raipur", "Jaipur", "GGN");

        Map<Object, List<String>> res = list.stream().collect(Collectors.groupingBy(w -> w.length()));

        System.out.println(res);
    }
}
