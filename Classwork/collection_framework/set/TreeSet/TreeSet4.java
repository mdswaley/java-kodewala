package collection_framework.set.TreeSet;

import java.util.Set;
import java.util.TreeSet;

public class TreeSet4 {
    public static void main(String[] args) {
        Set<Order> orders = new TreeSet<>();

        Order o1 = new Order("TV", "Electronic");
        Order o2 = new Order("Laptop", "Electronic");
        Order o3 = new Order("Mobile", "Electronic");
        Order o4 = new Order("Refrigerator", "Electronic");
        Order o5 = new Order("Washing Machine", "Electronic");
        Order o6 = new Order("Table", "Furniture");
        Order o7 = new Order("Chair", "Furniture");
        Order o8 = new Order("Sofa", "Furniture");

        orders.add(o1);
        orders.add(o2);
        orders.add(o3);
        orders.add(o4);
        orders.add(o5);
        orders.add(o6);
        orders.add(o7);
        orders.add(o8);

        for (Order order : orders){
            System.out.println("Item name : "+order.itemName+" Item electronic : "+order.itemType);
        }

        System.out.println(orders);

    }
}

// Exception in thread "main" java.lang.ClassCastException:
// class collection_framework.set.TreeSet.Order

// Order object are not comparable
class Order implements Comparable<Order>{
    String itemName;
    String itemType;

    public Order(String itemName, String itemType) {
        this.itemName = itemName;
        this.itemType = itemType;
    }

    @Override
    public int compareTo(Order o) {
        System.out.println(" comparing(new) : "+this.itemName+" , against(existing elements) : "+o.itemName);
        System.out.println("result : "+this.itemName.compareTo(o.itemName));

        return this.itemName.compareTo(o.itemName);
    }
}
