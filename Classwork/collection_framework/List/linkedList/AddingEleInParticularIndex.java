package collection_framework.List.linkedList;

import java.util.LinkedList;

public class AddingEleInParticularIndex {
    public static void main(String[] args) {
        LinkedList<String> str = new LinkedList<>();

        str.add("BLR");
        str.add("HYD");
        str.add("CH");
        str.add("MYSORE");
        str.add("DL");
        str.add("AHM");

        str.add(2, "PUN"); // in this case there is no shifting happens
//        bcz LinkedList is not CML (Continuos Memory location) each value can store in different location
//        so while adding new value it simple connect prev and next to the given index value.

        System.out.println(str);
    }
}
