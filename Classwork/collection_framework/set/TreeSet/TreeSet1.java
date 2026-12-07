package collection_framework.set.TreeSet;

import java.util.Set;
import java.util.TreeSet;

public class TreeSet1 {
    public static void main(String[] args) {
        Set<String> set = new TreeSet<>();

        set.add("Bangalore");
        set.add("bangalore");
        set.add("Ahmadabad");

        System.out.println(set);
    }
}

// TreeSet
//

// case 1
// B ascii value = 66
// b ascii value = 98
// res = B - b => 66 - 98 = -ve (first one is smaller "Bangalore")

// case 2
// A ascii value = 65
// b ascii value = 98
// B ascii value = 66
// res = A - b = 65 - 98 = -ve (so, A first)
// res = A - B = 65 - 66 = -ve (so, A first)

// case 3
// suppose AA and AA both are same
// res = A - A = 65 - 65 = 0 (so, same as insertion order)

