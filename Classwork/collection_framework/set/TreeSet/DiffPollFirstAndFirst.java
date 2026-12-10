package collection_framework.set.TreeSet;

import java.util.TreeSet;

public class DiffPollFirstAndFirst {
    public static void main(String[] args) {
        TreeSet<Integer> set = new TreeSet<>();

        set.add(30);
        set.add(10);
        set.add(20);

        System.out.println(set.pollFirst()); // remove 1st smallest element and print it
        System.out.println(set.first()); // return 1st smallest element
        System.out.println(set);
    }
}
