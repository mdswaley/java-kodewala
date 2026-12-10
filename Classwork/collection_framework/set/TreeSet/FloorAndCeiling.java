package collection_framework.set.TreeSet;


import java.util.TreeSet;

public class FloorAndCeiling {
    public static void main(String[] args) {
        TreeSet<Integer> set = new TreeSet<>();

        set.add(10);
        set.add(30);
        set.add(20);

//       Note :- descendingSet() are TreeSet class extra methods. so if you use Set interface reference it will not work.
        System.out.println(set.descendingSet()); // sort the set in descending order
        System.out.println(set); // Note:- it doesn't reverse the original set. so actual set remains same
    }
}
