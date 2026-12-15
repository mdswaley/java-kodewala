package collection_framework.IterableInterface;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class WaysOfIterating {
    public static void main(String[] args) {
        List<String> employees = new ArrayList<>();

        employees.add("Raaj");
        employees.add("Alice");
        employees.add("Bob");
        employees.add("Danish");

//        For loop (Traditional loop)
        System.out.println("Traditional for loop");
        for (int i=0;i<employees.size();i++){
            System.out.println(employees.get(i));
        }


//        For-each loop
        System.out.println("for-each loop");
        for(String employee : employees){
            System.out.println(employee);
        }

//        using Iterator
        System.out.println("Using Iterator");
        Iterator<String> itr = employees.iterator();

//        This will work only for List and Set
        while (itr.hasNext()){ // check if next element is available or not --> forward direction (not backward)
            String getting = itr.next(); // getting current element

            System.out.println(getting);
        }
    }
}
