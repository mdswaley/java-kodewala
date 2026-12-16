package collection_framework.List.TrickyCase;

import java.util.Arrays;
import java.util.List;

public class ArrayAsList {
    public static void main(String[] args) {
        List<String> set = Arrays.asList("BLR", "DL", "AHM");

        set.add("Mysore"); // not allowed bcz of fixed - size while using Arrays.asList()

//        we can set or get the element. but cannot add or remove

        System.out.println(set);
    }
}
