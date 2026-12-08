package collection_framework.set.TreeSet;

import java.util.Set;
import java.util.TreeSet;

public class IfCompareToReturn {
    public static void main(String[] args) {
        Set<Product> set = new TreeSet<>();

        set.add(new Product("TShirt"));
        set.add(new Product("Pent"));
        set.add(new Product("TShirt"));
        set.add(new Product("Jeans"));

        System.out.println(set.size());

        for (Product p : set){
            System.out.println(p.name);
        }
    }
}

class Product implements Comparable<Product>{
    String name;

    public Product(String name){
        this.name = name;
    }

    @Override
    public int compareTo(Product o) {
        return -1;
    }
}

//  Because compareTo() always returns -1, every comparison tells the TreeSet:
//  "The new object is smaller than the existing object."
//  Therefore, it keeps moving towards the left side of the tree.

// About uniqueness:-
// Since compareTo() never returns 0, TreeSet never receives an ordering-equality result from your comparator.
//Therefore, it can insert both "TShirt" objects, even though their names are identical.
