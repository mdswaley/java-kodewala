package collection_framework.List;

import java.util.ArrayList;
import java.util.List;

public class FindCitiesStartsWithM {
    public static void main(String[] args) {
//        Storage
        List<String> cities = new ArrayList<>();

        cities.add("BLR");
        cities.add("Ch");
        cities.add("Mumbai");
        cities.add("Hyd");
        cities.add("Mysore");

//        Process the data
        for (String city:cities){
            if (city.startsWith("M")){
                System.out.println(city);
            }
        }
    }
}

// Collection means store and process the data
