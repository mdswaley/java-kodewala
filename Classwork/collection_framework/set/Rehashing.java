package collection_framework.set;

import java.util.HashSet;

public class Rehashing {
    public static void main(String[] args) {

//        capacity :- 16

//        loadFactor :- - default loadFactor is .75 or 75%
//                      - It means Java allows the HashSet's internal capacity to reach 75% before resizing.

//        Threshold :- - Threshold is the maximum number of elements the HashSet can hold before resizing is triggered.
//                   formula :- Threshold = Capacity * LoadFactor
//                              or 75% of 16 = 12

        HashSet<String> cities = new HashSet<>();

        cities.add("Bangalore");
        cities.add("Mumbai");
        cities.add("Delhi");
        cities.add("Chennai");
        cities.add("Hyderabad");
        cities.add("Kolkata");
        cities.add("Pune");
        cities.add("Bhubaneswar");
        cities.add("Jaipur");
        cities.add("Lucknow");
        cities.add("Ahmedabad");
        cities.add("Indore"); // 12th element will not change the capacity.
        // After adding 13th element will change also rehashing the elements.
        System.out.println(cities);
        cities.add("Kochi");

        System.out.println("Total Cities: " + cities.size());
        System.out.println(cities);
    }
}
