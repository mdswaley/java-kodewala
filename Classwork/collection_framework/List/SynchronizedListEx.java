package collection_framework.List;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SynchronizedListEx {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();

        list.add("MD");
        list.add("Swaley");
        list.add("Raaj");
        list.add("Pr");

        List<String> sync = Collections.synchronizedList(list);

        System.out.println(sync);
    }
}
