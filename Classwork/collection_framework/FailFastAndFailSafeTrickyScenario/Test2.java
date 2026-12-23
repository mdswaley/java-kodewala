package collection_framework.FailFastAndFailSafeTrickyScenario;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Test2 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();

        list.add("Dooms");
        list.add("Captain America");
        list.add("Loki"); // here the modification happened
        list.add("Thor"); // Last Iteration
//        if you don't add 2 other element. you will not get exception
//        list.add("Amar");
//        list.add("Ram");

        Iterator<String> itr = list.iterator(); // itr works on same list

        while (itr.hasNext()){
            String value = itr.next();

            if (value.equals("Loki")){
                list.remove(1);
            }
        }

        System.out.println(list);
    }
}
