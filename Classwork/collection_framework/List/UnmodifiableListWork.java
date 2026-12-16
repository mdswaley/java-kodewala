package collection_framework.List;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class UnmodifiableListWork {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();

        list.add("Raaj");
        list.add("Dooms");
        list.add("Thor");
        list.add("Loki");

//        suppose there is a requirement not to modify after initialize the value

        List<String> unmodifiableList = Collections.unmodifiableList(list); // How work behind the seen
        unmodifiableList.add(0,"CA"); // got exception UnsupportedOperationException

        System.out.println(unmodifiableList);
    }
}
