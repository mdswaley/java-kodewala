package collection_framework.IterableInterface;

import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;

public class ListIteratorEx {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10, 20, 30, 40, 50, 60);

//        ListIterator use for travers both forward and backward direction
//        only use for List
        ListIterator<Integer> li = list.listIterator();

        System.out.println("Forward direction");
        while (li.hasNext()){ // cursor start from 0
            System.out.println(li.next());
        }

        System.out.println("Backward direction");
        while (li.hasPrevious()){ // cursor start from last index
            System.out.println(li.previous());
        }
    }
}
