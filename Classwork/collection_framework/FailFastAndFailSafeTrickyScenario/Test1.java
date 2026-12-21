package collection_framework.FailFastAndFailSafeTrickyScenario;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Test1 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();

        list.add("Dooms");
        list.add("Captain America");
        list.add("Loki");
        list.add("Thor");

        Iterator<String> itr = list.iterator();

        while (itr.hasNext()){
            System.out.println(itr.next()); // print :- Dooms
            list.add("Bob"); // modCount increase and expectedModCount would same as
        }
    }
}
