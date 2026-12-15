package collection_framework.IterableInterface.SetIterator;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class UsingSet2 {
    public static void main(String[] args) {
        Set<Integer> set = new HashSet<>();

        set.add(10);
        set.add(20);
        set.add(30);

        Iterator<Integer> itr = set.iterator();

//        [20, 10, 30]

        while (itr.hasNext()){ // step 1:- element available = 20 ; step 4:- still element available = 30
            System.out.println(itr.next()); // step 2:- Print 20 ; Then move cursor to next which is 10; step 5:- print 30; move cursor to next

            if (itr.next() == 20){ // Step 3:- 10 != 20. again call next(). so cursor move to next which is 30;
                                    // step 6:- No elements available so got exception (NoSuchElementException)
                System.out.println("found 20");
            }
        }
    }
}
