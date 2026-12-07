package collection_framework.set.LinkedHashSet;

import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSet1 {
    public static void main(String[] args) {
        Set<String> set = new LinkedHashSet<>();

        set.add("BLR");
        set.add("Delhi");
        set.add("GGN");
        set.add("AHM");
        set.add("HYD");
        set.add("CH");
        set.add("BLR");
        set.add("CH");

        System.out.println(set);
    }
}
