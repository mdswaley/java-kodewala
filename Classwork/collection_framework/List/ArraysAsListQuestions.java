package collection_framework.List;

import java.util.Arrays;
import java.util.List;

public class ArraysAsListQuestions {
    public static void main(String[] args) {

//        Arrays.asList() returns a fixed-size list, not an immutable list or cannot increase its capacity/size.
        List<String> arr = Arrays.asList("A", "B", "C");

//        allowed. bcz it will not change the size
        arr.set(1, "X");

//        Not allowed. bcz decrease the size
        arr.remove("C");

//        This will change size of the array from 3 to 4
//        So it will throw UnsupportedOperationException
        arr.add("D");

        System.out.println(arr);
    }
}

// It allows:
//- get() – Yes
//- set() – Yes
//- add() – No
//- remove() – No