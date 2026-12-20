package collection_framework.FailFast;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();

        list.add("Dooms");
        list.add("Thor");
        list.add("Loki");
        list.add("Captain America");

//        for loop, for-each
        Iterator<String> itr = list.iterator();

        while (itr.hasNext()){
            String element = itr.next();

            list.remove(1);

            System.out.println(element);
        }

    }
}
