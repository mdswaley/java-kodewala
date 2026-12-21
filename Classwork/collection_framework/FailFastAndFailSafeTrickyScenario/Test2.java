package collection_framework.FailFastAndFailSafeTrickyScenario;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Test2 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();

        list.add("Dooms");
        list.add("Captain America");
        list.add("Loki");
        list.add("Thor");

        Iterator<String> itr = list.iterator(); // itr works on same list

        while (itr.hasNext()){
            String value = itr.next();

            if (value.equals("Loki")){
                list.remove(2);
            }
        }

        System.out.println(list);
    }
}
