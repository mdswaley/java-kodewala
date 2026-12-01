package collection_framework.set;

import java.util.HashSet;

public class DuplicateElements {
    public static void main(String[] args) {
//        Set contains only unique elements
        HashSet<String> set = new HashSet<>();

        set.add("Java");
        set.add("Python");
        set.add("Java");
        set.add("Spring");
        set.add("Python");

        System.out.println(set.size()); // 3
        System.out.println(set);
    }
}
