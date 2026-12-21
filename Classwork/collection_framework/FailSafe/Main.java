package collection_framework.FailSafe;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class Main {
    public static void main(String[] args) {
        CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>();

        list.add("Dooms");
        list.add("Thor");
        list.add("Loki");
        list.add("Captain America");

//        list = ["Dooms", "Thor", "Loki", "CaptainAmerica"]
//        snapshot = ["Dooms", "Thor", "Loki", "CaptainAmerica"]

        Iterator<String> itr = list.iterator(); // reference of list

        while (itr.hasNext()){ // reading snapshot
            String element = itr.next();

            list.remove("Loki");

            System.out.println(element);
        }

        System.out.println(list);
    }
}
