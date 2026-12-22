package collection_framework.StreamAPI;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Stream1 {
    public static void main(String[] args) {
        //        Storage
        List<String> cities = new ArrayList<>();

        cities.add("BLR");
        cities.add("Ch");
        cities.add("Mumbai");
        cities.add("Hyd");
        cities.add("Mysore");

        //        Process the data
//        for (String city:cities){
//            if (city.startsWith("M")){
//                System.out.println(city);
//            }
//        }

//        java 8  onwards --> Stream API
        Stream<String> stream = cities.stream(); // converting collection to stream

//        Transform all the element to lower case
        Stream<String> transformedStream = stream.map(city -> city.toLowerCase());

//        find the city starts with "m"
        Stream<String> filteredStream = transformedStream.filter(c -> c.startsWith("m"));

//        collect the stream to List
        List<String> res = filteredStream.collect(Collectors.toList());

//        Count the element in list after filtered
        long countElement = res.stream().count();

        System.out.println(res);
        System.out.println(countElement);

    }
}
// need to do :- find cities length > 6
